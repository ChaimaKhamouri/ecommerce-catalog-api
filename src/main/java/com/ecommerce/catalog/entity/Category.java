package com.ecommerce.catalog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une catégorie dans le catalogue e-commerce.
 * Une catégorie peut contenir des sous-catégories et/ou des produits.
 */
@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la catégorie est obligatoire")
    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    // Relation auto-référentielle: une catégorie peut avoir une catégorie parente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnore
    private Category parentCategory;

    // Une catégorie peut avoir plusieurs sous-catégories
    @OneToMany(mappedBy = "parentCategory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Category> subCategories = new ArrayList<>();

    // Une catégorie peut contenir plusieurs produits
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> products = new ArrayList<>();

    /**
     * Méthode helper pour ajouter une sous-catégorie.
     * Maintient la cohérence bidirectionnelle de la relation.
     */
    public void addSubCategory(Category subCategory) {
        subCategories.add(subCategory);
        subCategory.setParentCategory(this);
    }

    /**
     * Méthode helper pour retirer une sous-catégorie.
     */
    public void removeSubCategory(Category subCategory) {
        subCategories.remove(subCategory);
        subCategory.setParentCategory(null);
    }

    /**
     * Méthode helper pour ajouter un produit.
     */
    public void addProduct(Product product) {
        products.add(product);
        product.setCategory(this);
    }

    /**
     * Méthode helper pour retirer un produit.
     */
    public void removeProduct(Product product) {
        products.remove(product);
        product.setCategory(null);
    }
}

