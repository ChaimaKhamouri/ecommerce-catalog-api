package com.ecommerce.catalog.repository;

import com.ecommerce.catalog.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository pour l'entité Cart.
 * Gère les opérations de persistence pour les paniers.
 */
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    /**
     * Trouve les paniers créés après une date donnée.
     * 
     * @param date la date de référence
     * @return la liste des paniers
     */
    List<Cart> findByCreatedAtAfter(LocalDateTime date);

    /**
     * Trouve les paniers modifiés après une date donnée.
     * 
     * @param date la date de référence
     * @return la liste des paniers
     */
    List<Cart> findByUpdatedAtAfter(LocalDateTime date);
}

