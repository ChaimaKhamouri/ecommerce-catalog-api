package com.ecommerce.catalog.repository;

import com.ecommerce.catalog.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité Category.
 * Gère les opérations de persistence pour les catégories.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Trouve toutes les catégories racines (sans parent).
     * 
     * @return la liste des catégories racines
     */
    List<Category> findByParentCategoryIsNull();

    /**
     * Trouve toutes les sous-catégories d'une catégorie parente.
     * 
     * @param parentId l'ID de la catégorie parente
     * @return la liste des sous-catégories
     */
    List<Category> findByParentCategoryId(Long parentId);

    /**
     * Trouve les catégories par nom (recherche insensible à la casse).
     * 
     * @param name le nom à rechercher
     * @return la liste des catégories correspondantes
     */
    List<Category> findByNameContainingIgnoreCase(String name);

    /**
     * Vérifie si une catégorie existe par son nom.
     * 
     * @param name le nom à vérifier
     * @return true si la catégorie existe
     */
    boolean existsByName(String name);
}

