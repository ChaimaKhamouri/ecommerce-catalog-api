# Guide de Démarrage Rapide

## 🚀 Lancement en 3 Étapes

### 1. Installer les prérequis
- **Java 21** : [Télécharger ici](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+** : [Télécharger ici](https://maven.apache.org/download.cgi)

### 2. Lancer l'application

```bash
cd c:\Users\HP\ecommerce-catalog-api
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`

### 3. Tester l'API

Ouvrez votre navigateur ou utilisez curl :

```bash
# Voir toutes les catégories (avec données de test)
curl http://localhost:8080/api/categories

# Voir tous les produits
curl http://localhost:8080/api/products

# Créer un panier
curl -X POST http://localhost:8080/api/carts
```

## 📊 Console H2 (Base de données)

Pour visualiser les données :
1. Ouvrir : http://localhost:8080/h2-console
2. JDBC URL : `jdbc:h2:mem:ecommerce_catalog`
3. Username : `sa`
4. Password : (laisser vide)

## 🧪 Données de Test Disponibles

Au démarrage, l'application charge automatiquement :

### Catégories
- **Électronique** (ID: 1)
  - Téléphones (ID: 4)
  - Ordinateurs (ID: 5)
  - Accessoires (ID: 6)
- **Vêtements** (ID: 2)
  - Homme (ID: 7)
  - Femme (ID: 8)
- **Livres** (ID: 3)

### Produits (18 produits au total)
- 3 téléphones (iPhone, Samsung, Google)
- 3 ordinateurs (MacBook, Dell, Lenovo)
- 3 accessoires (Casque, Souris, Clavier)
- 6 vêtements
- 3 livres

## 📝 Exemples Rapides

### Exemple 1 : Consulter une catégorie avec ses produits

```bash
curl http://localhost:8080/api/categories/4
```

Vous verrez la catégorie "Téléphones" avec tous ses produits.

### Exemple 2 : Créer un panier et ajouter des produits

```bash
# 1. Créer un panier
curl -X POST http://localhost:8080/api/carts

# Réponse : {"id": 1, "items": [], "totalAmount": 0, ...}

# 2. Ajouter 2 iPhones (produit ID 1)
curl -X POST http://localhost:8080/api/carts/1/items \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 2}'

# 3. Voir le panier avec le total
curl http://localhost:8080/api/carts/1
```

### Exemple 3 : Rechercher des produits

```bash
# Rechercher "iPhone"
curl "http://localhost:8080/api/products/search?name=iphone"

# Voir les produits en stock
curl http://localhost:8080/api/products/available
```

## 📚 Documentation Complète

- **README.md** : Documentation complète de l'API
- **API_EXAMPLES.md** : Exemples détaillés d'utilisation
- **IMPLEMENTATION_NOTES.md** : Notes techniques et architecture

## 🆘 Problèmes Courants

### "mvn : Le terme 'mvn' n'est pas reconnu"
Maven n'est pas dans le PATH. Ajoutez Maven à votre PATH ou utilisez le chemin complet :
```bash
C:\path\to\maven\bin\mvn spring-boot:run
```

### "Java version not supported"
Assurez-vous d'avoir Java 21. Vérifiez avec :
```bash
java -version
```

### Port 8080 déjà utilisé
Modifiez le port dans `src/main/resources/application.properties` :
```properties
server.port=8081
```

## ✅ Checklist de Vérification

- [ ] Java 21 installé
- [ ] Maven installé
- [ ] Projet téléchargé/cloné
- [ ] `mvn spring-boot:run` lance l'application
- [ ] http://localhost:8080/api/categories retourne des données
- [ ] Console H2 accessible

## 🎯 Prochaines Étapes

1. Explorez l'API avec les exemples fournis
2. Testez la création de catégories et produits
3. Créez un panier d'achat complet
4. Consultez la console H2 pour voir les données
5. Lisez IMPLEMENTATION_NOTES.md pour comprendre l'architecture

---

**Besoin d'aide ?** Consultez les fichiers de documentation ou les logs de l'application.

