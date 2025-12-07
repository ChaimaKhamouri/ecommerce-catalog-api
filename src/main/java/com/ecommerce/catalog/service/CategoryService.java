package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.CategoryRequest;
import com.ecommerce.catalog.dto.CategoryResponse;
import com.ecommerce.catalog.dto.ProductResponse;
import com.ecommerce.catalog.entity.Category;
import com.ecommerce.catalog.exception.ResourceNotFoundException;
import com.ecommerce.catalog.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service gérant la logique métier des catégories.
 * Implémente toutes les opérations CRUD et les règles métier.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * Récupère toutes les catégories.
     * 
     * @return la liste de toutes les catégories
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        log.info("Récupération de toutes les catégories");
        return categoryRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Récupère toutes les catégories racines (sans parent).
     * 
     * @return la liste des catégories racines
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getRootCategories() {
        log.info("Récupération des catégories racines");
        return categoryRepository.findByParentCategoryIsNull().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Récupère une catégorie par son ID.
     * 
     * @param id l'ID de la catégorie
     * @return la catégorie trouvée
     * @throws ResourceNotFoundException si la catégorie n'existe pas
     */
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long id) {
        log.info("Récupération de la catégorie avec l'ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie", id));
        return convertToResponse(category);
    }

    /**
     * Récupère les sous-catégories d'une catégorie parente.
     * 
     * @param parentId l'ID de la catégorie parente
     * @return la liste des sous-catégories
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getSubCategories(Long parentId) {
        log.info("Récupération des sous-catégories de la catégorie ID: {}", parentId);
        // Vérifie que la catégorie parente existe
        if (!categoryRepository.existsById(parentId)) {
            throw new ResourceNotFoundException("Catégorie", parentId);
        }
        return categoryRepository.findByParentCategoryId(parentId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Crée une nouvelle catégorie.
     * 
     * @param request les données de la nouvelle catégorie
     * @return la catégorie créée
     */
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        log.info("Création d'une nouvelle catégorie: {}", request.getName());
        
        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        // Si une catégorie parente est spécifiée, la récupérer
        if (request.getParentCategoryId() != null) {
            Category parentCategory = categoryRepository.findById(request.getParentCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Catégorie parente", request.getParentCategoryId()));
            category.setParentCategory(parentCategory);
        }

        Category savedCategory = categoryRepository.save(category);
        log.info("Catégorie créée avec succès avec l'ID: {}", savedCategory.getId());
        
        return convertToResponse(savedCategory);
    }

    /**
     * Met à jour une catégorie existante.
     * 
     * @param id l'ID de la catégorie à modifier
     * @param request les nouvelles données
     * @return la catégorie mise à jour
     * @throws ResourceNotFoundException si la catégorie n'existe pas
     */
    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        log.info("Mise à jour de la catégorie ID: {}", id);
        
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie", id));

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        // Mise à jour de la catégorie parente si nécessaire
        if (request.getParentCategoryId() != null) {
            if (!request.getParentCategoryId().equals(id)) {
                Category parentCategory = categoryRepository.findById(request.getParentCategoryId())
                        .orElseThrow(() -> new ResourceNotFoundException("Catégorie parente", request.getParentCategoryId()));
                category.setParentCategory(parentCategory);
            } else {
                log.warn("Tentative de définir la catégorie comme son propre parent, ignoré");
            }
        } else {
            category.setParentCategory(null);
        }

        Category updatedCategory = categoryRepository.save(category);
        log.info("Catégorie ID: {} mise à jour avec succès", id);
        
        return convertToResponse(updatedCategory);
    }

    /**
     * Supprime une catégorie.
     * Supprime également toutes ses sous-catégories et produits associés (cascade).
     * 
     * @param id l'ID de la catégorie à supprimer
     * @throws ResourceNotFoundException si la catégorie n'existe pas
     */
    @Transactional
    public void deleteCategory(Long id) {
        log.info("Suppression de la catégorie ID: {}", id);
        
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie", id));

        categoryRepository.delete(category);
        log.info("Catégorie ID: {} supprimée avec succès", id);
    }

    /**
     * Recherche des catégories par nom.
     * 
     * @param name le nom à rechercher
     * @return la liste des catégories correspondantes
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> searchCategoriesByName(String name) {
        log.info("Recherche de catégories avec le nom: {}", name);
        return categoryRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Convertit une entité Category en CategoryResponse.
     * 
     * @param category l'entité à convertir
     * @return le DTO de réponse
     */
    private CategoryResponse convertToResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        
        if (category.getParentCategory() != null) {
            response.setParentCategoryId(category.getParentCategory().getId());
        }

        // Conversion des sous-catégories (sans récursion profonde pour éviter les boucles)
        List<CategoryResponse> subCategories = category.getSubCategories().stream()
                .map(subCat -> {
                    CategoryResponse subResponse = new CategoryResponse();
                    subResponse.setId(subCat.getId());
                    subResponse.setName(subCat.getName());
                    subResponse.setDescription(subCat.getDescription());
                    return subResponse;
                })
                .collect(Collectors.toList());
        response.setSubCategories(subCategories);

        // Conversion des produits
        List<ProductResponse> products = category.getProducts().stream()
                .map(product -> {
                    ProductResponse prodResponse = new ProductResponse();
                    prodResponse.setId(product.getId());
                    prodResponse.setName(product.getName());
                    prodResponse.setPrice(product.getPrice());
                    prodResponse.setStockQuantity(product.getStockQuantity());
                    prodResponse.setCategoryId(category.getId());
                    prodResponse.setCategoryName(category.getName());
                    return prodResponse;
                })
                .collect(Collectors.toList());
        response.setProducts(products);

        return response;
    }
}

