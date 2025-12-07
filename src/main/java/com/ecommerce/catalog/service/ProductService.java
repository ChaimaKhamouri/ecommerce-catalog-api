package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.ProductRequest;
import com.ecommerce.catalog.dto.ProductResponse;
import com.ecommerce.catalog.entity.Category;
import com.ecommerce.catalog.entity.Product;
import com.ecommerce.catalog.exception.ResourceNotFoundException;
import com.ecommerce.catalog.repository.CategoryRepository;
import com.ecommerce.catalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service gérant la logique métier des produits.
 * Implémente toutes les opérations CRUD et les règles métier.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Récupère tous les produits.
     * 
     * @return la liste de tous les produits
     */
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        log.info("Récupération de tous les produits");
        return productRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un produit par son ID.
     * 
     * @param id l'ID du produit
     * @return le produit trouvé
     * @throws ResourceNotFoundException si le produit n'existe pas
     */
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        log.info("Récupération du produit avec l'ID: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit", id));
        return convertToResponse(product);
    }

    /**
     * Récupère tous les produits d'une catégorie.
     * 
     * @param categoryId l'ID de la catégorie
     * @return la liste des produits de la catégorie
     */
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCategory(Long categoryId) {
        log.info("Récupération des produits de la catégorie ID: {}", categoryId);
        // Vérifie que la catégorie existe
        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotFoundException("Catégorie", categoryId);
        }
        return productRepository.findByCategoryId(categoryId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Récupère les produits disponibles en stock.
     * 
     * @return la liste des produits en stock
     */
    @Transactional(readOnly = true)
    public List<ProductResponse> getAvailableProducts() {
        log.info("Récupération des produits disponibles en stock");
        return productRepository.findAvailableProducts().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Crée un nouveau produit.
     * 
     * @param request les données du nouveau produit
     * @return le produit créé
     * @throws ResourceNotFoundException si la catégorie n'existe pas
     */
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Création d'un nouveau produit: {}", request.getName());

        // Récupère la catégorie
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie", request.getCategoryId()));

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);
        log.info("Produit créé avec succès avec l'ID: {}", savedProduct.getId());

        return convertToResponse(savedProduct);
    }

    /**
     * Met à jour un produit existant.
     * 
     * @param id l'ID du produit à modifier
     * @param request les nouvelles données
     * @return le produit mis à jour
     * @throws ResourceNotFoundException si le produit ou la catégorie n'existe pas
     */
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        log.info("Mise à jour du produit ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit", id));

        // Récupère la catégorie
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie", request.getCategoryId()));

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(category);

        Product updatedProduct = productRepository.save(product);
        log.info("Produit ID: {} mis à jour avec succès", id);

        return convertToResponse(updatedProduct);
    }

    /**
     * Supprime un produit.
     * 
     * @param id l'ID du produit à supprimer
     * @throws ResourceNotFoundException si le produit n'existe pas
     */
    @Transactional
    public void deleteProduct(Long id) {
        log.info("Suppression du produit ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit", id));

        productRepository.delete(product);
        log.info("Produit ID: {} supprimé avec succès", id);
    }

    /**
     * Recherche des produits par nom.
     * 
     * @param name le nom à rechercher
     * @return la liste des produits correspondants
     */
    @Transactional(readOnly = true)
    public List<ProductResponse> searchProductsByName(String name) {
        log.info("Recherche de produits avec le nom: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Convertit une entité Product en ProductResponse.
     * 
     * @param product l'entité à convertir
     * @return le DTO de réponse
     */
    private ProductResponse convertToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        
        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());
        }

        return response;
    }
}

