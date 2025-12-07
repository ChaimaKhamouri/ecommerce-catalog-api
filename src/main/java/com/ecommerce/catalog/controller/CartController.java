package com.ecommerce.catalog.controller;

import com.ecommerce.catalog.dto.CartItemRequest;
import com.ecommerce.catalog.dto.CartResponse;
import com.ecommerce.catalog.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des paniers d'achat.
 * Fournit les endpoints pour toutes les opérations sur les paniers.
 */
@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /**
     * GET /api/carts - Récupère tous les paniers.
     * 
     * @return la liste de tous les paniers
     */
    @GetMapping
    public ResponseEntity<List<CartResponse>> getAllCarts() {
        List<CartResponse> carts = cartService.getAllCarts();
        return ResponseEntity.ok(carts);
    }

    /**
     * GET /api/carts/{id} - Récupère un panier par son ID.
     * 
     * @param id l'ID du panier
     * @return le panier trouvé
     */
    @GetMapping("/{id}")
    public ResponseEntity<CartResponse> getCartById(@PathVariable Long id) {
        CartResponse cart = cartService.getCartById(id);
        return ResponseEntity.ok(cart);
    }

    /**
     * POST /api/carts - Crée un nouveau panier vide.
     * 
     * @return le panier créé avec le statut HTTP 201 (Created)
     */
    @PostMapping
    public ResponseEntity<CartResponse> createCart() {
        CartResponse cart = cartService.createCart();
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    /**
     * POST /api/carts/{id}/items - Ajoute un produit au panier.
     * 
     * @param id l'ID du panier
     * @param request les données de l'article à ajouter
     * @return le panier mis à jour
     */
    @PostMapping("/{id}/items")
    public ResponseEntity<CartResponse> addItemToCart(
            @PathVariable Long id,
            @Valid @RequestBody CartItemRequest request) {
        CartResponse cart = cartService.addItemToCart(id, request);
        return ResponseEntity.ok(cart);
    }

    /**
     * PUT /api/carts/{cartId}/items/{productId} - Met à jour la quantité d'un produit.
     * 
     * @param cartId l'ID du panier
     * @param productId l'ID du produit
     * @param request les nouvelles données
     * @return le panier mis à jour
     */
    @PutMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartResponse> updateCartItem(
            @PathVariable Long cartId,
            @PathVariable Long productId,
            @Valid @RequestBody CartItemRequest request) {
        CartResponse cart = cartService.updateCartItem(cartId, productId, request);
        return ResponseEntity.ok(cart);
    }

    /**
     * DELETE /api/carts/{cartId}/items/{productId} - Retire un produit du panier.
     * 
     * @param cartId l'ID du panier
     * @param productId l'ID du produit à retirer
     * @return le panier mis à jour
     */
    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartResponse> removeItemFromCart(
            @PathVariable Long cartId,
            @PathVariable Long productId) {
        CartResponse cart = cartService.removeItemFromCart(cartId, productId);
        return ResponseEntity.ok(cart);
    }

    /**
     * DELETE /api/carts/{id}/clear - Vide le panier de tous ses articles.
     * 
     * @param id l'ID du panier
     * @return le panier vide
     */
    @DeleteMapping("/{id}/clear")
    public ResponseEntity<CartResponse> clearCart(@PathVariable Long id) {
        CartResponse cart = cartService.clearCart(id);
        return ResponseEntity.ok(cart);
    }

    /**
     * DELETE /api/carts/{id} - Supprime un panier.
     * 
     * @param id l'ID du panier à supprimer
     * @return le statut HTTP 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return ResponseEntity.noContent().build();
    }
}

