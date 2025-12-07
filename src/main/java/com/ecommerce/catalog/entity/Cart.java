package com.ecommerce.catalog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un panier d'achat.
 * Un panier contient plusieurs articles (CartItem).
 */
@Entity
@Table(name = "carts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Un panier contient plusieurs articles
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    /**
     * Initialise les timestamps lors de la création.
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * Met à jour le timestamp de modification.
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Calcule le montant total du panier.
     * 
     * @return le montant total de tous les articles
     */
    public BigDecimal getTotalAmount() {
        return items.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Ajoute un article au panier.
     * Si le produit existe déjà, augmente la quantité.
     * 
     * @param product le produit à ajouter
     * @param quantity la quantité à ajouter
     */
    public void addItem(Product product, int quantity) {
        // Vérifie si le produit est déjà dans le panier
        CartItem existingItem = items.stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            // Augmente la quantité de l'article existant
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        } else {
            // Crée un nouvel article
            CartItem newItem = new CartItem();
            newItem.setCart(this);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setUnitPrice(product.getPrice());
            items.add(newItem);
        }
    }

    /**
     * Retire un produit du panier.
     * 
     * @param productId l'ID du produit à retirer
     */
    public void removeItem(Long productId) {
        items.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    /**
     * Met à jour la quantité d'un article.
     * 
     * @param productId l'ID du produit
     * @param quantity la nouvelle quantité
     */
    public void updateItemQuantity(Long productId, int quantity) {
        CartItem item = items.stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produit non trouvé dans le panier"));

        if (quantity <= 0) {
            removeItem(productId);
        } else {
            item.setQuantity(quantity);
        }
    }

    /**
     * Vide le panier de tous ses articles.
     */
    public void clear() {
        items.clear();
    }
}

