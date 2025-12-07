package com.ecommerce.catalog.config;

import com.ecommerce.catalog.entity.Category;
import com.ecommerce.catalog.entity.Product;
import com.ecommerce.catalog.repository.CategoryRepository;
import com.ecommerce.catalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Initialise la base de données avec des données de test au démarrage.
 * Utile pour le développement et les tests.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        log.info("Initialisation des données de test...");

        // Création des catégories principales
        Category electronics = createCategory("Électronique", "Appareils électroniques et accessoires");
        Category clothing = createCategory("Vêtements", "Vêtements pour hommes et femmes");
        Category books = createCategory("Livres", "Livres et e-books");

        // Création des sous-catégories pour Électronique
        Category phones = createCategory("Téléphones", "Smartphones et accessoires", electronics);
        Category computers = createCategory("Ordinateurs", "PC portables et de bureau", electronics);
        Category accessories = createCategory("Accessoires", "Accessoires électroniques", electronics);

        // Création des sous-catégories pour Vêtements
        Category menClothing = createCategory("Homme", "Vêtements pour hommes", clothing);
        Category womenClothing = createCategory("Femme", "Vêtements pour femmes", clothing);

        // Création des produits pour Téléphones
        createProduct("iPhone 15 Pro", new BigDecimal("1199.99"), 15, phones);
        createProduct("Samsung Galaxy S24", new BigDecimal("999.99"), 20, phones);
        createProduct("Google Pixel 8", new BigDecimal("799.99"), 10, phones);

        // Création des produits pour Ordinateurs
        createProduct("MacBook Pro 16", new BigDecimal("2499.99"), 8, computers);
        createProduct("Dell XPS 15", new BigDecimal("1799.99"), 12, computers);
        createProduct("Lenovo ThinkPad X1", new BigDecimal("1599.99"), 15, computers);

        // Création des produits pour Accessoires
        createProduct("Casque Bluetooth Sony", new BigDecimal("299.99"), 25, accessories);
        createProduct("Souris Logitech MX Master", new BigDecimal("99.99"), 30, accessories);
        createProduct("Clavier mécanique", new BigDecimal("149.99"), 18, accessories);

        // Création des produits pour Vêtements Homme
        createProduct("Chemise blanche", new BigDecimal("49.99"), 50, menClothing);
        createProduct("Jean slim", new BigDecimal("79.99"), 40, menClothing);
        createProduct("Veste en cuir", new BigDecimal("299.99"), 10, menClothing);

        // Création des produits pour Vêtements Femme
        createProduct("Robe d'été", new BigDecimal("89.99"), 35, womenClothing);
        createProduct("Pantalon élégant", new BigDecimal("69.99"), 45, womenClothing);
        createProduct("Manteau d'hiver", new BigDecimal("199.99"), 12, womenClothing);

        // Création des produits pour Livres
        createProduct("Clean Code - Robert C. Martin", new BigDecimal("39.99"), 100, books);
        createProduct("Design Patterns", new BigDecimal("44.99"), 75, books);
        createProduct("The Pragmatic Programmer", new BigDecimal("42.99"), 85, books);

        log.info("Données de test initialisées avec succès!");
    }

    /**
     * Crée et sauvegarde une catégorie.
     * 
     * @param name le nom de la catégorie
     * @param description la description
     * @return la catégorie créée
     */
    private Category createCategory(String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        return categoryRepository.save(category);
    }

    /**
     * Crée et sauvegarde une catégorie avec un parent.
     * 
     * @param name le nom de la catégorie
     * @param description la description
     * @param parent la catégorie parente
     * @return la catégorie créée
     */
    private Category createCategory(String name, String description, Category parent) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        category.setParentCategory(parent);
        return categoryRepository.save(category);
    }

    /**
     * Crée et sauvegarde un produit.
     * 
     * @param name le nom du produit
     * @param price le prix
     * @param stock la quantité en stock
     * @param category la catégorie
     * @return le produit créé
     */
    private Product createProduct(String name, BigDecimal price, Integer stock, Category category) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setStockQuantity(stock);
        product.setCategory(category);
        return productRepository.save(product);
    }
}

