package com.ecommerce.catalog.repository;

import com.ecommerce.catalog.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité CartItem.
 * Gère les opérations de persistence pour les articles du panier.
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    /**
     * Trouve tous les articles d'un panier spécifique.
     * 
     * @param cartId l'ID du panier
     * @return la liste des articles
     */
    List<CartItem> findByCartId(Long cartId);

    /**
     * Trouve un article spécifique dans un panier.
     * 
     * @param cartId l'ID du panier
     * @param productId l'ID du produit
     * @return l'article s'il existe
     */
    Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);
}

