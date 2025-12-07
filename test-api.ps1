# Script PowerShell pour tester l'API E-Commerce Catalog
# Usage: .\test-api.ps1

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Test de l'API E-Commerce Catalog" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$baseUrl = "http://localhost:8080"

# Fonction pour afficher les résultats
function Test-Endpoint {
    param (
        [string]$Name,
        [string]$Url,
        [string]$Method = "GET",
        [string]$Body = $null
    )
    
    Write-Host "Test: $Name" -ForegroundColor Yellow
    Write-Host "URL: $Method $Url" -ForegroundColor Gray
    
    try {
        if ($Body) {
            $response = Invoke-RestMethod -Uri $Url -Method $Method -ContentType "application/json" -Body $Body -ErrorAction Stop
        } else {
            $response = Invoke-RestMethod -Uri $Url -Method $Method -ErrorAction Stop
        }
        Write-Host "✓ SUCCÈS" -ForegroundColor Green
        return $response
    }
    catch {
        Write-Host "✗ ÉCHEC: $($_.Exception.Message)" -ForegroundColor Red
        return $null
    }
    Write-Host ""
}

# Vérifier si le serveur est démarré
Write-Host "1. Vérification du serveur..." -ForegroundColor Cyan
try {
    $null = Invoke-RestMethod -Uri "$baseUrl/api/categories" -Method GET -TimeoutSec 2 -ErrorAction Stop
    Write-Host "✓ Le serveur est démarré" -ForegroundColor Green
    Write-Host ""
}
catch {
    Write-Host "✗ Le serveur n'est pas démarré!" -ForegroundColor Red
    Write-Host "Lancez d'abord l'application avec: mvn spring-boot:run" -ForegroundColor Yellow
    Write-Host ""
    exit 1
}

# Test 1: Récupérer toutes les catégories
Write-Host "2. Test des Catégories" -ForegroundColor Cyan
$categories = Test-Endpoint "Récupérer toutes les catégories" "$baseUrl/api/categories"
if ($categories) {
    Write-Host "   Nombre de catégories: $($categories.Count)" -ForegroundColor Gray
}

# Test 2: Récupérer tous les produits
Write-Host "3. Test des Produits" -ForegroundColor Cyan
$products = Test-Endpoint "Récupérer tous les produits" "$baseUrl/api/products"
if ($products) {
    Write-Host "   Nombre de produits: $($products.Count)" -ForegroundColor Gray
}

# Test 3: Créer un nouveau panier
Write-Host "4. Test du Panier" -ForegroundColor Cyan
$cart = Test-Endpoint "Créer un nouveau panier" "$baseUrl/api/carts" "POST"
if ($cart) {
    $cartId = $cart.id
    Write-Host "   Panier créé avec ID: $cartId" -ForegroundColor Gray
    
    # Test 4: Ajouter un produit au panier
    if ($products -and $products.Count -gt 0) {
        $productId = $products[0].id
        $addItemBody = @{
            productId = $productId
            quantity = 2
        } | ConvertTo-Json
        
        $updatedCart = Test-Endpoint "Ajouter un produit au panier" "$baseUrl/api/carts/$cartId/items" "POST" $addItemBody
        if ($updatedCart) {
            Write-Host "   Produit ajouté. Total: $($updatedCart.totalAmount) €" -ForegroundColor Gray
            Write-Host "   Nombre d'articles: $($updatedCart.totalItems)" -ForegroundColor Gray
        }
        
        # Test 5: Récupérer le panier
        $cartDetails = Test-Endpoint "Récupérer le panier" "$baseUrl/api/carts/$cartId"
        if ($cartDetails) {
            Write-Host "   Panier contient $($cartDetails.items.Count) ligne(s)" -ForegroundColor Gray
        }
    }
}

# Test 6: Recherche de produits
Write-Host "5. Test de Recherche" -ForegroundColor Cyan
$searchResults = Test-Endpoint "Rechercher 'iPhone'" "$baseUrl/api/products/search?name=iphone"
if ($searchResults) {
    Write-Host "   Résultats trouvés: $($searchResults.Count)" -ForegroundColor Gray
}

# Test 7: Produits disponibles
$availableProducts = Test-Endpoint "Produits en stock" "$baseUrl/api/products/available"
if ($availableProducts) {
    Write-Host "   Produits disponibles: $($availableProducts.Count)" -ForegroundColor Gray
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Tests terminés!" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Pour plus de tests, consultez:" -ForegroundColor Yellow
Write-Host "  - README.md" -ForegroundColor Gray
Write-Host "  - API_EXAMPLES.md" -ForegroundColor Gray
Write-Host "  - Console H2: http://localhost:8080/h2-console" -ForegroundColor Gray

