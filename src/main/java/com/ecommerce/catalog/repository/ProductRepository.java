package com.ecommerce.catalog.repository;

import com.ecommerce.catalog.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité Product.
 * Gère les opérations de persistence pour les produits.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Trouve tous les produits d'une catégorie spécifique.
     * 
     * @param categoryId l'ID de la catégorie
     * @return la liste des produits
     */
    List<Product> findByCategoryId(Long categoryId);

    /**
     * Trouve les produits par nom (recherche insensible à la casse).
     * 
     * @param name le nom à rechercher
     * @return la liste des produits correspondants
     */
    List<Product> findByNameContainingIgnoreCase(String name);

    /**
     * Trouve les produits disponibles en stock (quantité > 0).
     * 
     * @return la liste des produits en stock
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0")
    List<Product> findAvailableProducts();

    /**
     * Trouve les produits en rupture de stock.
     * 
     * @return la liste des produits en rupture
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity = 0")
    List<Product> findOutOfStockProducts();
}

