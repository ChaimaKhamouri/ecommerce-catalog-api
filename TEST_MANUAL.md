# Guide de Test Manuel - E-Commerce Catalog API

## Méthode 1 : Test avec le Script PowerShell (Recommandé) 🎯

### Étape 1 : Lancer l'application

Ouvrez un premier terminal PowerShell :

```powershell
cd c:\Users\HP\ecommerce-catalog-api
mvn spring-boot:run
```

Attendez le message : `Started CatalogApiApplication`

### Étape 2 : Exécuter le script de test

Ouvrez un DEUXIÈME terminal PowerShell :

```powershell
cd c:\Users\HP\ecommerce-catalog-api
.\test-api.ps1
```

Le script va automatiquement tester :
- ✅ Les catégories
- ✅ Les produits
- ✅ La création de panier
- ✅ L'ajout d'articles
- ✅ La recherche

---

## Méthode 2 : Test avec votre Navigateur Web 🌐

### Une fois l'application lancée, ouvrez ces URLs :

1. **Voir toutes les catégories** :
   ```
   http://localhost:8080/api/categories
   ```

2. **Voir tous les produits** :
   ```
   http://localhost:8080/api/products
   ```

3. **Voir les produits en stock** :
   ```
   http://localhost:8080/api/products/available
   ```

4. **Rechercher un produit** :
   ```
   http://localhost:8080/api/products/search?name=iphone
   ```

5. **Console de base de données H2** :
   ```
   http://localhost:8080/h2-console
   ```
   - JDBC URL: `jdbc:h2:mem:ecommerce_catalog`
   - Username: `sa`
   - Password: (laisser vide)

---

## Méthode 3 : Test avec PowerShell Invoke-RestMethod 💻

### Test 1 : Récupérer les catégories

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/categories" -Method GET | ConvertTo-Json -Depth 10
```

### Test 2 : Récupérer les produits

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method GET | ConvertTo-Json -Depth 5
```

### Test 3 : Créer un panier

```powershell
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts" -Method POST
Write-Host "Panier créé avec ID: $($cart.id)"
```

### Test 4 : Ajouter un produit au panier

```powershell
# Remplacez 1 par l'ID du panier créé ci-dessus
$cartId = 1
$body = @{
    productId = 1
    quantity = 2
} | ConvertTo-Json

$result = Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId/items" -Method POST -ContentType "application/json" -Body $body
Write-Host "Total du panier: $($result.totalAmount) €"
```

### Test 5 : Voir le panier

```powershell
$cartId = 1
Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId" -Method GET | ConvertTo-Json -Depth 5
```

### Test 6 : Créer une nouvelle catégorie

```powershell
$newCategory = @{
    name = "Test Category"
    description = "Ma catégorie de test"
    parentCategoryId = $null
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/categories" -Method POST -ContentType "application/json" -Body $newCategory
```

### Test 7 : Créer un nouveau produit

```powershell
$newProduct = @{
    name = "Produit Test"
    price = 99.99
    stockQuantity = 50
    categoryId = 1
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method POST -ContentType "application/json" -Body $newProduct
```

---

## Méthode 4 : Test avec curl (si installé) 🔧

### Installation de curl (si nécessaire)

curl est généralement inclus dans Windows 10+. Vérifiez :

```powershell
curl --version
```

### Tests avec curl

```bash
# Catégories
curl http://localhost:8080/api/categories

# Produits
curl http://localhost:8080/api/products

# Créer un panier
curl -X POST http://localhost:8080/api/carts

# Ajouter un produit au panier (remplacez 1 par l'ID du panier)
curl -X POST http://localhost:8080/api/carts/1/items -H "Content-Type: application/json" -d "{\"productId\": 1, \"quantity\": 2}"

# Voir le panier
curl http://localhost:8080/api/carts/1
```

---

## Méthode 5 : Test avec Postman 📮

### Configuration Postman

1. **Télécharger Postman** : https://www.postman.com/downloads/

2. **Créer une nouvelle collection** : "E-Commerce API"

3. **Ajouter une variable d'environnement** :
   - Variable : `baseUrl`
   - Valeur : `http://localhost:8080`

4. **Créer des requêtes** :

#### GET - Toutes les catégories
```
GET {{baseUrl}}/api/categories
```

#### GET - Tous les produits
```
GET {{baseUrl}}/api/products
```

#### POST - Créer un panier
```
POST {{baseUrl}}/api/carts
```

#### POST - Ajouter un produit
```
POST {{baseUrl}}/api/carts/1/items
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

---

## 🔍 Vérifications Importantes

### 1. Vérifier que l'application démarre correctement

Dans les logs, vous devriez voir :

```
Started CatalogApiApplication in X.XXX seconds
Initialisation des données de test...
Données de test initialisées avec succès!
```

### 2. Vérifier les données de test

L'application doit charger automatiquement :
- **3** catégories principales
- **5** sous-catégories
- **18** produits

Vérifiez avec :
```powershell
$categories = Invoke-RestMethod -Uri "http://localhost:8080/api/categories" -Method GET
Write-Host "Nombre de catégories: $($categories.Count)"

$products = Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method GET
Write-Host "Nombre de produits: $($products.Count)"
```

### 3. Vérifier la base de données H2

1. Ouvrir : http://localhost:8080/h2-console
2. Se connecter avec :
   - JDBC URL: `jdbc:h2:mem:ecommerce_catalog`
   - Username: `sa`
   - Password: (vide)
3. Exécuter ces requêtes SQL :

```sql
-- Compter les catégories
SELECT COUNT(*) FROM CATEGORIES;

-- Compter les produits
SELECT COUNT(*) FROM PRODUCTS;

-- Voir tous les produits avec leurs catégories
SELECT p.NAME, p.PRICE, p.STOCK_QUANTITY, c.NAME as CATEGORY
FROM PRODUCTS p
LEFT JOIN CATEGORIES c ON p.CATEGORY_ID = c.ID;

-- Voir la hiérarchie des catégories
SELECT c1.NAME as PARENT, c2.NAME as CHILD
FROM CATEGORIES c1
LEFT JOIN CATEGORIES c2 ON c2.PARENT_ID = c1.ID
WHERE c1.PARENT_ID IS NULL;
```

---

## ✅ Checklist de Test Complète

Cochez chaque test au fur et à mesure :

### Tests de Base
- [ ] L'application démarre sans erreur
- [ ] Port 8080 est accessible
- [ ] Les données de test sont chargées (18 produits)
- [ ] Console H2 est accessible

### Tests des Catégories
- [ ] GET toutes les catégories retourne des données
- [ ] GET catégorie par ID fonctionne
- [ ] POST créer une nouvelle catégorie
- [ ] PUT modifier une catégorie
- [ ] DELETE supprimer une catégorie
- [ ] Recherche par nom fonctionne

### Tests des Produits
- [ ] GET tous les produits retourne des données
- [ ] GET produit par ID fonctionne
- [ ] GET produits par catégorie fonctionne
- [ ] GET produits disponibles fonctionne
- [ ] POST créer un nouveau produit
- [ ] PUT modifier un produit
- [ ] DELETE supprimer un produit
- [ ] Recherche par nom fonctionne

### Tests du Panier
- [ ] POST créer un panier retourne un ID
- [ ] POST ajouter un produit au panier
- [ ] Le total se calcule automatiquement
- [ ] PUT modifier la quantité d'un produit
- [ ] DELETE retirer un produit du panier
- [ ] DELETE vider le panier
- [ ] DELETE supprimer le panier

### Tests de Validation
- [ ] Erreur si produit ID invalide
- [ ] Erreur si catégorie ID invalide
- [ ] Erreur si quantité négative
- [ ] Erreur si prix négatif
- [ ] Erreur si nom vide
- [ ] Erreur si stock insuffisant

---

## 🆘 Résolution de Problèmes

### Problème : "Port 8080 already in use"

**Solution** :
```powershell
# Trouver le processus utilisant le port 8080
netstat -ano | findstr :8080

# Tuer le processus (remplacez PID par le numéro de processus)
taskkill /PID <PID> /F
```

### Problème : "mvn command not found"

**Solution** : Utilisez le Maven Wrapper ou installez Maven
```powershell
# Option 1 : Télécharger Maven
# https://maven.apache.org/download.cgi

# Option 2 : Utiliser Maven via IDE (IntelliJ, Eclipse, VS Code)
```

### Problème : "Cannot connect to H2 Console"

**Vérifications** :
1. L'application est bien démarrée
2. URL correcte : http://localhost:8080/h2-console
3. JDBC URL : `jdbc:h2:mem:ecommerce_catalog`
4. Username : `sa`
5. Password : (laisser VIDE)

### Problème : "No data found"

**Solution** : Vérifiez les logs pour voir si DataInitializer s'est exécuté :
```
Recherchez dans les logs :
"Initialisation des données de test..."
"Données de test initialisées avec succès!"
```

---

## 📊 Test de Performance Rapide

```powershell
# Mesurer le temps de réponse
Measure-Command {
    Invoke-RestMethod -Uri "http://localhost:8080/api/products" -Method GET
}
```

Le temps devrait être < 500ms pour la première requête, < 100ms ensuite.

---

## 🎯 Scénario de Test Complet

Voici un scénario complet à exécuter :

```powershell
# 1. Créer un panier
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts" -Method POST
$cartId = $cart.id
Write-Host "✓ Panier créé : ID $cartId"

# 2. Ajouter 2 iPhones
$item1 = @{ productId = 1; quantity = 2 } | ConvertTo-Json
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId/items" -Method POST -ContentType "application/json" -Body $item1
Write-Host "✓ 2 iPhones ajoutés. Total: $($cart.totalAmount) €"

# 3. Ajouter 1 Samsung
$item2 = @{ productId = 2; quantity = 1 } | ConvertTo-Json
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId/items" -Method POST -ContentType "application/json" -Body $item2
Write-Host "✓ 1 Samsung ajouté. Total: $($cart.totalAmount) €"

# 4. Modifier la quantité d'iPhones à 3
$update = @{ productId = 1; quantity = 3 } | ConvertTo-Json
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId/items/1" -Method PUT -ContentType "application/json" -Body $update
Write-Host "✓ Quantité modifiée. Nouveau total: $($cart.totalAmount) €"

# 5. Retirer le Samsung
$cart = Invoke-RestMethod -Uri "http://localhost:8080/api/carts/$cartId/items/2" -Method DELETE
Write-Host "✓ Samsung retiré. Total final: $($cart.totalAmount) €"

# 6. Afficher le résumé
Write-Host "`nRésumé du panier:"
Write-Host "  - Articles: $($cart.totalItems)"
Write-Host "  - Total: $($cart.totalAmount) €"
```

---

**Bonne chance avec vos tests ! 🚀**

