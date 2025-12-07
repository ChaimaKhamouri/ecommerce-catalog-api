package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.CartItemRequest;
import com.ecommerce.catalog.dto.CartItemResponse;
import com.ecommerce.catalog.dto.CartResponse;
import com.ecommerce.catalog.entity.Cart;
import com.ecommerce.catalog.entity.CartItem;
import com.ecommerce.catalog.entity.Product;
import com.ecommerce.catalog.exception.InsufficientStockException;
import com.ecommerce.catalog.exception.InvalidOperationException;
import com.ecommerce.catalog.exception.ResourceNotFoundException;
import com.ecommerce.catalog.repository.CartRepository;
import com.ecommerce.catalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service gérant la logique métier des paniers.
 * Implémente toutes les opérations sur les paniers d'achat.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    /**
     * Récupère tous les paniers.
     * 
     * @return la liste de tous les paniers
     */
    @Transactional(readOnly = true)
    public List<CartResponse> getAllCarts() {
        log.info("Récupération de tous les paniers");
        return cartRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un panier par son ID.
     * 
     * @param id l'ID du panier
     * @return le panier trouvé
     * @throws ResourceNotFoundException si le panier n'existe pas
     */
    @Transactional(readOnly = true)
    public CartResponse getCartById(Long id) {
        log.info("Récupération du panier avec l'ID: {}", id);
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", id));
        return convertToResponse(cart);
    }

    /**
     * Crée un nouveau panier vide.
     * 
     * @return le panier créé
     */
    @Transactional
    public CartResponse createCart() {
        log.info("Création d'un nouveau panier");
        
        Cart cart = new Cart();
        Cart savedCart = cartRepository.save(cart);
        
        log.info("Panier créé avec succès avec l'ID: {}", savedCart.getId());
        return convertToResponse(savedCart);
    }

    /**
     * Ajoute un produit au panier.
     * Si le produit existe déjà, augmente sa quantité.
     * 
     * @param cartId l'ID du panier
     * @param request les données de l'article à ajouter
     * @return le panier mis à jour
     * @throws ResourceNotFoundException si le panier ou le produit n'existe pas
     * @throws InsufficientStockException si le stock est insuffisant
     */
    @Transactional
    public CartResponse addItemToCart(Long cartId, CartItemRequest request) {
        log.info("Ajout du produit ID {} au panier ID {}", request.getProductId(), cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", cartId));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Produit", request.getProductId()));

        // Vérifie la disponibilité du stock
        if (!product.isAvailable(request.getQuantity())) {
            throw new InsufficientStockException(
                    product.getId(),
                    request.getQuantity(),
                    product.getStockQuantity()
            );
        }

        // Ajoute l'article au panier
        cart.addItem(product, request.getQuantity());

        Cart updatedCart = cartRepository.save(cart);
        log.info("Produit ajouté au panier avec succès");

        return convertToResponse(updatedCart);
    }

    /**
     * Met à jour la quantité d'un produit dans le panier.
     * 
     * @param cartId l'ID du panier
     * @param productId l'ID du produit
     * @param request les nouvelles données
     * @return le panier mis à jour
     * @throws ResourceNotFoundException si le panier ou le produit n'existe pas
     * @throws InsufficientStockException si le stock est insuffisant
     */
    @Transactional
    public CartResponse updateCartItem(Long cartId, Long productId, CartItemRequest request) {
        log.info("Mise à jour de la quantité du produit ID {} dans le panier ID {}", productId, cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", cartId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Produit", productId));

        // Vérifie que le produit existe dans le panier
        boolean productInCart = cart.getItems().stream()
                .anyMatch(item -> item.getProduct().getId().equals(productId));

        if (!productInCart) {
            throw new InvalidOperationException("Le produit n'est pas dans le panier");
        }

        // Vérifie la disponibilité du stock
        if (!product.isAvailable(request.getQuantity())) {
            throw new InsufficientStockException(
                    product.getId(),
                    request.getQuantity(),
                    product.getStockQuantity()
            );
        }

        // Met à jour la quantité
        cart.updateItemQuantity(productId, request.getQuantity());

        Cart updatedCart = cartRepository.save(cart);
        log.info("Quantité mise à jour avec succès");

        return convertToResponse(updatedCart);
    }

    /**
     * Retire un produit du panier.
     * 
     * @param cartId l'ID du panier
     * @param productId l'ID du produit à retirer
     * @return le panier mis à jour
     * @throws ResourceNotFoundException si le panier n'existe pas
     */
    @Transactional
    public CartResponse removeItemFromCart(Long cartId, Long productId) {
        log.info("Retrait du produit ID {} du panier ID {}", productId, cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", cartId));

        cart.removeItem(productId);

        Cart updatedCart = cartRepository.save(cart);
        log.info("Produit retiré du panier avec succès");

        return convertToResponse(updatedCart);
    }

    /**
     * Vide complètement le panier.
     * 
     * @param cartId l'ID du panier
     * @return le panier vide
     * @throws ResourceNotFoundException si le panier n'existe pas
     */
    @Transactional
    public CartResponse clearCart(Long cartId) {
        log.info("Vidage du panier ID {}", cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", cartId));

        cart.clear();

        Cart updatedCart = cartRepository.save(cart);
        log.info("Panier vidé avec succès");

        return convertToResponse(updatedCart);
    }

    /**
     * Supprime un panier.
     * 
     * @param id l'ID du panier à supprimer
     * @throws ResourceNotFoundException si le panier n'existe pas
     */
    @Transactional
    public void deleteCart(Long id) {
        log.info("Suppression du panier ID: {}", id);

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Panier", id));

        cartRepository.delete(cart);
        log.info("Panier ID: {} supprimé avec succès", id);
    }

    /**
     * Convertit une entité Cart en CartResponse.
     * 
     * @param cart l'entité à convertir
     * @return le DTO de réponse
     */
    private CartResponse convertToResponse(Cart cart) {
        CartResponse response = new CartResponse();
        response.setId(cart.getId());
        response.setCreatedAt(cart.getCreatedAt());
        response.setUpdatedAt(cart.getUpdatedAt());

        // Conversion des articles du panier
        List<CartItemResponse> items = cart.getItems().stream()
                .map(this::convertCartItemToResponse)
                .collect(Collectors.toList());
        response.setItems(items);

        // Calcul du montant total et du nombre total d'articles
        response.setTotalAmount(cart.getTotalAmount());
        response.setTotalItems(cart.getItems().stream()
                .mapToInt(CartItem::getQuantity)
                .sum());

        return response;
    }

    /**
     * Convertit une entité CartItem en CartItemResponse.
     * 
     * @param cartItem l'entité à convertir
     * @return le DTO de réponse
     */
    private CartItemResponse convertCartItemToResponse(CartItem cartItem) {
        CartItemResponse response = new CartItemResponse();
        response.setId(cartItem.getId());
        response.setProductId(cartItem.getProduct().getId());
        response.setProductName(cartItem.getProduct().getName());
        response.setUnitPrice(cartItem.getUnitPrice());
        response.setQuantity(cartItem.getQuantity());
        response.setSubtotal(cartItem.getSubtotal());

        return response;
    }
}

