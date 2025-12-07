# Guide : Démarrer avec un IDE

## 🎯 Méthode Recommandée : IntelliJ IDEA

### Pourquoi IntelliJ ?
- ✅ Maven intégré (pas besoin d'installation séparée)
- ✅ Support natif de Spring Boot
- ✅ Démarrage en 1 clic
- ✅ Version Community gratuite suffisante

---

## Étape par Étape avec IntelliJ IDEA

### 1. Télécharger IntelliJ IDEA (si pas déjà installé)
- **Lien** : https://www.jetbrains.com/idea/download/
- Téléchargez la **version Community** (gratuite)
- Installez-le normalement

### 2. Ouvrir le Projet
1. Lancez IntelliJ IDEA
2. Cliquez sur **"Open"**
3. Naviguez vers : `c:\Users\HP\ecommerce-catalog-api`
4. Sélectionnez le dossier et cliquez **OK**

### 3. Attendre l'Import Maven
- IntelliJ détecte automatiquement le fichier `pom.xml`
- En bas à droite, vous verrez : "Indexing..." puis "Downloading dependencies..."
- **Attendez que ce processus se termine** (1-5 minutes selon votre connexion)
- Une notification apparaîtra quand c'est terminé

### 4. Démarrer l'Application

#### Méthode A : Depuis le fichier principal
1. Dans l'arborescence à gauche, naviguez vers :
   ```
   src/main/java/com/ecommerce/catalog/CatalogApiApplication.java
   ```
2. Ouvrez le fichier
3. Vous verrez une **flèche verte ▶️** à côté de la classe et de la méthode `main`
4. Cliquez sur une des flèches → **"Run 'CatalogApiApplication'"**

#### Méthode B : Clic droit sur le projet
1. Clic droit sur le projet dans l'arborescence
2. **Run 'CatalogApiApplication'**

#### Méthode C : Menu supérieur
1. Run → Run...
2. Sélectionnez **'CatalogApiApplication'**

### 5. Vérifier le Démarrage
Dans la console en bas, vous devriez voir :

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

Started CatalogApiApplication in 3.456 seconds
Initialisation des données de test...
Données de test initialisées avec succès!
```

### 6. Tester l'API
Ouvrez votre navigateur :
```
http://localhost:8080/api/categories
```

Vous devriez voir des données JSON avec les catégories !

---

## Alternative : Visual Studio Code

### 1. Installer VS Code
- **Lien** : https://code.visualstudio.com/
- Téléchargez et installez

### 2. Installer les Extensions Nécessaires
Dans VS Code, ouvrez l'onglet Extensions (Ctrl+Shift+X) et installez :
- **Extension Pack for Java** (Microsoft)
- **Spring Boot Extension Pack** (Pivotal)

### 3. Ouvrir le Projet
1. File → Open Folder
2. Sélectionnez : `c:\Users\HP\ecommerce-catalog-api`
3. Attendez que VS Code charge le projet

### 4. Démarrer l'Application
1. Ouvrez : `src/main/java/com/ecommerce/catalog/CatalogApiApplication.java`
2. Au-dessus de la méthode `main`, vous verrez **"Run | Debug"**
3. Cliquez sur **"Run"**

### 5. Voir les Logs
Les logs apparaissent dans le terminal intégré en bas

---

## Alternative : Eclipse

### 1. Installer Eclipse
- **Lien** : https://www.eclipse.org/downloads/
- Téléchargez **Eclipse IDE for Java Developers**

### 2. Installer Spring Tools
1. Dans Eclipse : Help → Eclipse Marketplace
2. Recherchez : **Spring Tools 4**
3. Installez-le

### 3. Importer le Projet
1. File → Import
2. Maven → **Existing Maven Projects**
3. Browse vers : `c:\Users\HP\ecommerce-catalog-api`
4. Sélectionnez le projet et cliquez **Finish**

### 4. Démarrer l'Application
1. Clic droit sur le projet
2. Run As → **Spring Boot App**

Ou :
1. Clic droit sur `CatalogApiApplication.java`
2. Run As → **Java Application**

---

## Capture d'Écran - Ce que Vous Devriez Voir

### Dans IntelliJ IDEA :
```
[Structure du projet]
├── src
│   └── main
│       └── java
│           └── com.ecommerce.catalog
│               └── CatalogApiApplication.java ◄── Ouvrir ce fichier
│                   [Flèche verte ▶️ pour Run]
└── pom.xml
```

### Dans la Console (après démarrage) :
```
2024-12-07 10:30:00.123  INFO 12345 --- [main] c.e.c.CatalogApiApplication : Started CatalogApiApplication in 3.456 seconds (JVM running for 4.123)
2024-12-07 10:30:00.234  INFO 12345 --- [main] c.e.c.config.DataInitializer : Initialisation des données de test...
2024-12-07 10:30:00.456  INFO 12345 --- [main] c.e.c.config.DataInitializer : Données de test initialisées avec succès!
```

---

## ✅ Checklist de Vérification

- [ ] IDE installé (IntelliJ / VS Code / Eclipse)
- [ ] Projet ouvert dans l'IDE
- [ ] Dépendances Maven téléchargées
- [ ] Application démarrée (console affiche "Started")
- [ ] Données de test chargées (18 produits)
- [ ] http://localhost:8080/api/categories accessible

---

## 🎯 Avantages de l'IDE

### Avec IDE :
- ✅ **Pas besoin d'installer Maven séparément**
- ✅ **Démarrage en 1 clic**
- ✅ **Rechargement automatique** (avec Spring Boot DevTools)
- ✅ **Débogage facile** (breakpoints, step-by-step)
- ✅ **Auto-complétion** du code
- ✅ **Refactoring** facile

### Sans IDE (Maven en ligne de commande) :
- ⚠️ Nécessite installation de Maven
- ⚠️ Configuration du PATH
- ⚠️ Commandes en terminal
- ⚠️ Pas de débogage visuel

---

## 🚀 Après le Démarrage

### Tester l'API
```powershell
# Ouvrir un nouveau terminal PowerShell
cd c:\Users\HP\ecommerce-catalog-api
.\test-api.ps1
```

### Ou dans le navigateur :
- http://localhost:8080/api/categories
- http://localhost:8080/api/products
- http://localhost:8080/h2-console

---

## 💡 Conseil Pro

**IntelliJ IDEA est le plus recommandé** pour Spring Boot :
- Support natif excellent
- Maven intégré
- Spring Boot Dashboard
- Hot reload automatique

**Téléchargement IntelliJ IDEA Community** :
https://www.jetbrains.com/idea/download/?section=windows

---

## 🆘 Besoin d'Aide ?

Si vous avez des problèmes, vérifiez :
1. Java 21 est installé : `java -version`
2. L'IDE a fini de télécharger les dépendances
3. Le port 8080 est libre
4. Les logs n'affichent pas d'erreurs en rouge

---

**Bonne chance ! 🚀**

