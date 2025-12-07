# E-Commerce Catalog API

API REST pour la gestion d'un catalogue de produits et de paniers d'achat pour un site e-commerce.

## 📋 Description

Cette application implémente deux user stories principales :

### User Story 1 : Catalogue de Produits
- Gestion hiérarchique des catégories (catégories et sous-catégories)
- Gestion des produits avec nom, prix et quantité en stock
- Opérations CRUD complètes sur les catégories et produits
- Relations bidirectionnelles entre catégories et produits

### User Story 2 : Panier d'Achat
- Création de paniers d'achat
- Ajout, modification et suppression de produits dans le panier
- Calcul automatique du total du panier
- Gestion des quantités et validation du stock

## 🛠️ Technologies Utilisées

- **Java 21**
- **Spring Boot 3.2.0**
  - Spring Web (REST API)
  - Spring Data JPA (Persistence)
  - Spring Validation (Validation des données)
- **H2 Database** (Base de données en mémoire)
- **Lombok** (Réduction du code boilerplate)
- **Maven** (Gestion des dépendances)

## 🚀 Installation et Démarrage

### Prérequis
- Java 21 ou supérieur
- Maven 3.6 ou supérieur

### Démarrage de l'application

```bash
# Compiler le projet
mvn clean install

# Lancer l'application
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`

### Accès à la console H2

Pour consulter la base de données H2 :
- URL : `http://localhost:8080/h2-console`
- JDBC URL : `jdbc:h2:mem:ecommerce_catalog`
- Username : `sa`
- Password : (laisser vide)

## 📚 Documentation API

### Catégories

#### Récupérer toutes les catégories
```http
GET /api/categories
```

#### Récupérer les catégories racines
```http
GET /api/categories/root
```

#### Récupérer une catégorie par ID
```http
GET /api/categories/{id}
```

#### Récupérer les sous-catégories
```http
GET /api/categories/{id}/subcategories
```

#### Rechercher des catégories par nom
```http
GET /api/categories/search?name=électronique
```

#### Créer une catégorie
```http
POST /api/categories
Content-Type: application/json

{
  "name": "Électronique",
  "description": "Produits électroniques",
  "parentCategoryId": null
}
```

#### Mettre à jour une catégorie
```http
PUT /api/categories/{id}
Content-Type: application/json

{
  "name": "Électronique Modifiée",
  "description": "Description mise à jour",
  "parentCategoryId": null
}
```

#### Supprimer une catégorie
```http
DELETE /api/categories/{id}
```

### Produits

#### Récupérer tous les produits
```http
GET /api/products
```

#### Récupérer un produit par ID
```http
GET /api/products/{id}
```

#### Récupérer les produits d'une catégorie
```http
GET /api/products/category/{categoryId}
```

#### Récupérer les produits disponibles en stock
```http
GET /api/products/available
```

#### Rechercher des produits par nom
```http
GET /api/products/search?name=iphone
```

#### Créer un produit
```http
POST /api/products
Content-Type: application/json

{
  "name": "iPhone 15 Pro",
  "price": 1199.99,
  "stockQuantity": 15,
  "categoryId": 1
}
```

#### Mettre à jour un produit
```http
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "iPhone 15 Pro Max",
  "price": 1299.99,
  "stockQuantity": 20,
  "categoryId": 1
}
```

#### Supprimer un produit
```http
DELETE /api/products/{id}
```

### Paniers

#### Récupérer tous les paniers
```http
GET /api/carts
```

#### Récupérer un panier par ID
```http
GET /api/carts/{id}
```

#### Créer un nouveau panier
```http
POST /api/carts
```

#### Ajouter un produit au panier
```http
POST /api/carts/{id}/items
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

#### Mettre à jour la quantité d'un produit
```http
PUT /api/carts/{cartId}/items/{productId}
Content-Type: application/json

{
  "productId": 1,
  "quantity": 5
}
```

#### Retirer un produit du panier
```http
DELETE /api/carts/{cartId}/items/{productId}
```

#### Vider le panier
```http
DELETE /api/carts/{id}/clear
```

#### Supprimer un panier
```http
DELETE /api/carts/{id}
```

## 📊 Structure du Projet

```
src/main/java/com/ecommerce/catalog/
├── entity/              # Entités JPA
│   ├── Category.java
│   ├── Product.java
│   ├── Cart.java
│   └── CartItem.java
├── repository/          # Repositories Spring Data JPA
│   ├── CategoryRepository.java
│   ├── ProductRepository.java
│   ├── CartRepository.java
│   └── CartItemRepository.java
├── service/             # Services métier
│   ├── CategoryService.java
│   ├── ProductService.java
│   └── CartService.java
├── controller/          # Contrôleurs REST
│   ├── CategoryController.java
│   ├── ProductController.java
│   └── CartController.java
├── dto/                 # Data Transfer Objects
│   ├── CategoryRequest.java
│   ├── CategoryResponse.java
│   ├── ProductRequest.java
│   ├── ProductResponse.java
│   ├── CartRequest.java
│   ├── CartResponse.java
│   ├── CartItemRequest.java
│   └── CartItemResponse.java
├── exception/           # Gestion des exceptions
│   ├── ResourceNotFoundException.java
│   ├── InvalidOperationException.java
│   ├── InsufficientStockException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
└── config/              # Configuration
    └── DataInitializer.java
```

## ✨ Fonctionnalités Clés

### Gestion Hiérarchique des Catégories
- Support des catégories et sous-catégories à plusieurs niveaux
- Relations auto-référentielles entre catégories
- Cascade des suppressions (supprimer une catégorie supprime ses sous-catégories et produits)

### Validation des Données
- Validation automatique des requêtes avec Bean Validation
- Messages d'erreur personnalisés et détaillés
- Gestion centralisée des exceptions

### Gestion du Stock
- Vérification automatique de la disponibilité des produits
- Exception levée en cas de stock insuffisant
- Mise à jour du stock lors des opérations sur le panier

### Calcul Automatique du Panier
- Calcul automatique du sous-total pour chaque article
- Calcul automatique du total du panier
- Comptage du nombre total d'articles

## 🧪 Données de Test

Au démarrage, l'application initialise automatiquement des données de test :

**Catégories:**
- Électronique (avec sous-catégories : Téléphones, Ordinateurs, Accessoires)
- Vêtements (avec sous-catégories : Homme, Femme)
- Livres

**Produits:**
- 3 téléphones (iPhone, Samsung, Google)
- 3 ordinateurs (MacBook, Dell, Lenovo)
- 3 accessoires (Casque, Souris, Clavier)
- 6 vêtements (chemises, jeans, robes, etc.)
- 3 livres (Clean Code, Design Patterns, etc.)

## 🔒 Gestion des Erreurs

L'API retourne des réponses d'erreur standardisées :

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Produit avec l'ID 999 n'a pas été trouvé",
  "path": "/api/products/999"
}
```

### Codes d'erreur HTTP

- `200 OK` - Opération réussie
- `201 Created` - Ressource créée avec succès
- `204 No Content` - Suppression réussie
- `400 Bad Request` - Données invalides ou stock insuffisant
- `404 Not Found` - Ressource non trouvée
- `500 Internal Server Error` - Erreur serveur

## 📝 Exemples d'Utilisation

### Scénario Complet : Création d'un panier d'achat

```bash
# 1. Créer un nouveau panier
curl -X POST http://localhost:8080/api/carts

# Réponse : { "id": 1, "items": [], "totalAmount": 0, "totalItems": 0 }

# 2. Ajouter un produit au panier
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 2}'

# 3. Ajouter un autre produit
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{"productId": 2, "quantity": 1}'

# 4. Consulter le panier avec le total
curl http://localhost:8080/api/carts/1

# 5. Modifier la quantité d'un produit
curl -X PUT http://localhost:8080/api/carts/1/items/1 \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 3}'

# 6. Retirer un produit du panier
curl -X DELETE http://localhost:8080/api/carts/1/items/2
```

## 👨‍💻 Auteur

Développé dans le cadre d'un test technique de 2 heures.

## 📄 Licence

Ce projet est développé à des fins de démonstration et d'évaluation technique.

