# Exemples d'Utilisation de l'API E-Commerce Catalog

Ce document fournit des exemples concrets d'utilisation de l'API avec curl et des exemples de réponses.

## Table des Matières
1. [Gestion des Catégories](#gestion-des-catégories)
2. [Gestion des Produits](#gestion-des-produits)
3. [Gestion des Paniers](#gestion-des-paniers)
4. [Scénarios Complets](#scénarios-complets)

---

## Gestion des Catégories

### 1. Récupérer toutes les catégories

**Requête:**
```bash
curl -X GET http://localhost:8080/api/categories
```

**Réponse:**
```json
[
  {
    "id": 1,
    "name": "Électronique",
    "description": "Appareils électroniques et accessoires",
    "parentCategoryId": null,
    "subCategories": [
      {
        "id": 4,
        "name": "Téléphones",
        "description": "Smartphones et accessoires"
      },
      {
        "id": 5,
        "name": "Ordinateurs",
        "description": "PC portables et de bureau"
      }
    ],
    "products": []
  }
]
```

### 2. Créer une nouvelle catégorie racine

**Requête:**
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Sports",
    "description": "Équipements et vêtements de sport",
    "parentCategoryId": null
  }'
```

**Réponse:**
```json
{
  "id": 10,
  "name": "Sports",
  "description": "Équipements et vêtements de sport",
  "parentCategoryId": null,
  "subCategories": [],
  "products": []
}
```

### 3. Créer une sous-catégorie

**Requête:**
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Football",
    "description": "Équipements de football",
    "parentCategoryId": 10
  }'
```

### 4. Récupérer une catégorie spécifique

**Requête:**
```bash
curl -X GET http://localhost:8080/api/categories/1
```

### 5. Récupérer les sous-catégories d'une catégorie

**Requête:**
```bash
curl -X GET http://localhost:8080/api/categories/1/subcategories
```

### 6. Rechercher des catégories par nom

**Requête:**
```bash
curl -X GET "http://localhost:8080/api/categories/search?name=électronique"
```

### 7. Mettre à jour une catégorie

**Requête:**
```bash
curl -X PUT http://localhost:8080/api/categories/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Électronique & High-Tech",
    "description": "Tous les produits high-tech",
    "parentCategoryId": null
  }'
```

### 8. Supprimer une catégorie

**Requête:**
```bash
curl -X DELETE http://localhost:8080/api/categories/10
```

**Réponse:** 204 No Content

---

## Gestion des Produits

### 1. Récupérer tous les produits

**Requête:**
```bash
curl -X GET http://localhost:8080/api/products
```

**Réponse:**
```json
[
  {
    "id": 1,
    "name": "iPhone 15 Pro",
    "price": 1199.99,
    "stockQuantity": 15,
    "categoryId": 4,
    "categoryName": "Téléphones"
  },
  {
    "id": 2,
    "name": "Samsung Galaxy S24",
    "price": 999.99,
    "stockQuantity": 20,
    "categoryId": 4,
    "categoryName": "Téléphones"
  }
]
```

### 2. Créer un nouveau produit

**Requête:**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "OnePlus 12",
    "price": 899.99,
    "stockQuantity": 25,
    "categoryId": 4
  }'
```

**Réponse:**
```json
{
  "id": 20,
  "name": "OnePlus 12",
  "price": 899.99,
  "stockQuantity": 25,
  "categoryId": 4,
  "categoryName": "Téléphones"
}
```

### 3. Récupérer un produit spécifique

**Requête:**
```bash
curl -X GET http://localhost:8080/api/products/1
```

### 4. Récupérer les produits d'une catégorie

**Requête:**
```bash
curl -X GET http://localhost:8080/api/products/category/4
```

### 5. Récupérer les produits disponibles en stock

**Requête:**
```bash
curl -X GET http://localhost:8080/api/products/available
```

### 6. Rechercher des produits par nom

**Requête:**
```bash
curl -X GET "http://localhost:8080/api/products/search?name=iphone"
```

### 7. Mettre à jour un produit

**Requête:**
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15 Pro Max",
    "price": 1299.99,
    "stockQuantity": 18,
    "categoryId": 4
  }'
```

### 8. Supprimer un produit

**Requête:**
```bash
curl -X DELETE http://localhost:8080/api/products/20
```

---

## Gestion des Paniers

### 1. Créer un nouveau panier

**Requête:**
```bash
curl -X POST http://localhost:8080/api/carts
```

**Réponse:**
```json
{
  "id": 1,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00",
  "items": [],
  "totalAmount": 0.00,
  "totalItems": 0
}
```

### 2. Ajouter un produit au panier

**Requête:**
```bash
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```

**Réponse:**
```json
{
  "id": 1,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:32:00",
  "items": [
    {
      "id": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "unitPrice": 1199.99,
      "quantity": 2,
      "subtotal": 2399.98
    }
  ],
  "totalAmount": 2399.98,
  "totalItems": 2
}
```

### 3. Récupérer un panier

**Requête:**
```bash
curl -X GET http://localhost:8080/api/carts/1
```

### 4. Modifier la quantité d'un produit

**Requête:**
```bash
curl -X PUT http://localhost:8080/api/carts/1/items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 5
  }'
```

**Réponse:**
```json
{
  "id": 1,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:35:00",
  "items": [
    {
      "id": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "unitPrice": 1199.99,
      "quantity": 5,
      "subtotal": 5999.95
    }
  ],
  "totalAmount": 5999.95,
  "totalItems": 5
}
```

### 5. Retirer un produit du panier

**Requête:**
```bash
curl -X DELETE http://localhost:8080/api/carts/1/items/1
```

### 6. Vider le panier

**Requête:**
```bash
curl -X DELETE http://localhost:8080/api/carts/1/clear
```

**Réponse:**
```json
{
  "id": 1,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:40:00",
  "items": [],
  "totalAmount": 0.00,
  "totalItems": 0
}
```

### 7. Supprimer un panier

**Requête:**
```bash
curl -X DELETE http://localhost:8080/api/carts/1
```

---

## Scénarios Complets

### Scénario 1 : Créer une catégorie avec des produits

```bash
# 1. Créer une catégorie
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming",
    "description": "Consoles et jeux vidéo"
  }'

# Supposons que la catégorie créée a l'ID 11

# 2. Ajouter des produits à cette catégorie
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "PlayStation 5",
    "price": 499.99,
    "stockQuantity": 10,
    "categoryId": 11
  }'

curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Xbox Series X",
    "price": 499.99,
    "stockQuantity": 8,
    "categoryId": 11
  }'

# 3. Récupérer tous les produits de la catégorie
curl -X GET http://localhost:8080/api/products/category/11
```

### Scénario 2 : Parcours d'achat complet

```bash
# 1. Créer un panier
curl -X POST http://localhost:8080/api/carts

# Supposons que le panier a l'ID 2

# 2. Ajouter le premier produit
curl -X POST http://localhost:8080/api/carts/2/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1
  }'

# 3. Ajouter un deuxième produit
curl -X POST http://localhost:8080/api/carts/2/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 7,
    "quantity": 2
  }'

# 4. Modifier la quantité du premier produit
curl -X PUT http://localhost:8080/api/carts/2/items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'

# 5. Consulter le panier avec le total
curl -X GET http://localhost:8080/api/carts/2

# 6. Retirer un produit
curl -X DELETE http://localhost:8080/api/carts/2/items/7

# 7. Consulter le panier final
curl -X GET http://localhost:8080/api/carts/2
```

### Scénario 3 : Gestion d'erreurs

```bash
# 1. Tenter d'ajouter un produit avec stock insuffisant
# (génère une erreur 400 avec message d'erreur détaillé)
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1000
  }'

# Réponse d'erreur:
# {
#   "timestamp": "2024-01-15T10:45:00",
#   "status": 400,
#   "error": "Insufficient Stock",
#   "message": "Stock insuffisant pour le produit ID 1. Demandé: 1000, Disponible: 15",
#   "path": "/api/carts/1/items"
# }

# 2. Tenter d'accéder à un produit inexistant
# (génère une erreur 404)
curl -X GET http://localhost:8080/api/products/999

# Réponse d'erreur:
# {
#   "timestamp": "2024-01-15T10:46:00",
#   "status": 404,
#   "error": "Resource Not Found",
#   "message": "Produit avec l'ID 999 n'a pas été trouvé",
#   "path": "/api/products/999"
# }

# 3. Tenter de créer un produit avec des données invalides
# (génère une erreur 400 avec détails de validation)
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "",
    "price": -10,
    "stockQuantity": -5,
    "categoryId": 999
  }'

# Réponse d'erreur:
# {
#   "timestamp": "2024-01-15T10:47:00",
#   "status": 400,
#   "error": "Validation Failed",
#   "message": "La validation des données a échoué",
#   "path": "/api/products",
#   "validationErrors": {
#     "name": "Le nom du produit est obligatoire",
#     "price": "Le prix doit être supérieur à 0",
#     "stockQuantity": "La quantité en stock ne peut pas être négative"
#   }
# }
```

---

## Tests avec Postman

Si vous utilisez Postman, vous pouvez importer cette collection :

1. Créer une nouvelle collection "E-Commerce Catalog API"
2. Ajouter une variable d'environnement `baseUrl` = `http://localhost:8080`
3. Créer des requêtes pour chaque endpoint
4. Utiliser les variables `{{baseUrl}}` dans vos requêtes

Exemple de requête Postman :
```
POST {{baseUrl}}/api/carts/{{cartId}}/items
Content-Type: application/json

{
  "productId": {{productId}},
  "quantity": 2
}
```

