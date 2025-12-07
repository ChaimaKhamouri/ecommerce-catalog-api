package com.ecommerce.catalog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

/**
 * Entité représentant un produit dans le catalogue e-commerce.
 * Chaque produit appartient à une catégorie.
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du produit est obligatoire")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être supérieur à 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "La quantité en stock est obligatoire")
    @Min(value = 0, message = "La quantité en stock ne peut pas être négative")
    @Column(nullable = false)
    private Integer stockQuantity;

    // Relation avec la catégorie parente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @JsonIgnore
    private Category category;

    /**
     * Vérifie si le produit est disponible en stock.
     * 
     * @param quantity la quantité demandée
     * @return true si suffisamment de stock disponible
     */
    public boolean isAvailable(int quantity) {
        return this.stockQuantity >= quantity;
    }

    /**
     * Décrémente le stock du produit.
     * 
     * @param quantity la quantité à déduire
     */
    public void decrementStock(int quantity) {
        if (!isAvailable(quantity)) {
            throw new IllegalArgumentException("Stock insuffisant pour le produit: " + this.name);
        }
        this.stockQuantity -= quantity;
    }

    /**
     * Incrémente le stock du produit.
     * 
     * @param quantity la quantité à ajouter
     */
    public void incrementStock(int quantity) {
        this.stockQuantity += quantity;
    }
}

