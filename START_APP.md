# Comment Démarrer l'Application

## ⚠️ Maven n'est pas installé dans le PATH

Vous avez plusieurs options pour démarrer l'application :

---

## Option 1 : Installer Maven (Recommandé) ⭐

### Télécharger Maven
1. Allez sur : https://maven.apache.org/download.cgi
2. Téléchargez : **apache-maven-3.9.x-bin.zip**
3. Extrayez dans : `C:\Program Files\Apache\maven`

### Ajouter Maven au PATH
1. Clic droit sur "Ce PC" → Propriétés
2. Paramètres système avancés → Variables d'environnement
3. Dans "Variables système", trouvez "Path" et cliquez "Modifier"
4. Cliquez "Nouveau" et ajoutez : `C:\Program Files\Apache\maven\bin`
5. Cliquez OK sur toutes les fenêtres
6. **Redémarrez votre terminal PowerShell**

### Tester Maven
```powershell
mvn -version
```

### Démarrer l'application
```powershell
cd c:\Users\HP\ecommerce-catalog-api
mvn spring-boot:run
```

---

## Option 2 : Utiliser IntelliJ IDEA 🎯

### Si vous avez IntelliJ IDEA :

1. **Ouvrir le projet**
   - File → Open
   - Sélectionnez le dossier `c:\Users\HP\ecommerce-catalog-api`

2. **Attendre l'import Maven**
   - IntelliJ va automatiquement détecter le `pom.xml`
   - Attendez que les dépendances se téléchargent (barre de progression en bas)

3. **Démarrer l'application**
   - Ouvrez : `src/main/java/com/ecommerce/catalog/CatalogApiApplication.java`
   - Clic droit sur la classe → Run 'CatalogApiApplication'
   - OU cliquez sur la flèche verte ▶️ à côté de la méthode `main`

4. **Vérifier le démarrage**
   - Dans la console, vous devriez voir : `Started CatalogApiApplication`

---

## Option 3 : Utiliser Eclipse 🌙

### Si vous avez Eclipse :

1. **Ouvrir le projet**
   - File → Import → Maven → Existing Maven Projects
   - Sélectionnez : `c:\Users\HP\ecommerce-catalog-api`
   - Cliquez Finish

2. **Attendre l'import**
   - Eclipse va télécharger les dépendances Maven

3. **Démarrer l'application**
   - Clic droit sur le projet → Run As → Spring Boot App
   - OU clic droit sur `CatalogApiApplication.java` → Run As → Java Application

---

## Option 4 : Utiliser VS Code 📝

### Si vous avez Visual Studio Code :

1. **Installer les extensions**
   - Extension Pack for Java
   - Spring Boot Extension Pack

2. **Ouvrir le projet**
   - File → Open Folder
   - Sélectionnez : `c:\Users\HP\ecommerce-catalog-api`

3. **Attendre l'import Maven**
   - VS Code va détecter le projet Maven

4. **Démarrer l'application**
   - Ouvrez : `src/main/java/com/ecommerce/catalog/CatalogApiApplication.java`
   - Cliquez sur "Run" au-dessus de la méthode `main`
   - OU F5 pour déboguer

---

## Option 5 : Compiler et Exécuter Manuellement 🔧

Si vous avez Java mais pas Maven dans le PATH :

### Étape 1 : Trouver Maven
Maven est peut-être installé mais pas dans le PATH. Cherchez dans :
- `C:\Program Files\Apache\maven\bin\mvn.cmd`
- `C:\maven\bin\mvn.cmd`
- Ou vérifiez dans vos IDEs (IntelliJ/Eclipse incluent Maven)

### Étape 2 : Utiliser le chemin complet
```powershell
cd c:\Users\HP\ecommerce-catalog-api
"C:\chemin\vers\maven\bin\mvn.cmd" spring-boot:run
```

---

## Option 6 : Utiliser Maven depuis IntelliJ Terminal 🖥️

Si vous avez IntelliJ IDEA installé :

1. Ouvrez IntelliJ IDEA
2. Ouvrez le projet
3. Ouvrez le Terminal intégré (View → Tool Windows → Terminal)
4. IntelliJ utilise son propre Maven, donc cette commande devrait fonctionner :
```bash
mvn spring-boot:run
```

---

## ✅ Comment Vérifier que l'Application est Démarrée

Une fois lancée, vous devriez voir dans les logs :

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

[...] Started CatalogApiApplication in X.XXX seconds
[...] Initialisation des données de test...
[...] Données de test initialisées avec succès!
```

### Tester que l'application fonctionne :

#### Dans le navigateur :
```
http://localhost:8080/api/categories
```

#### Dans PowerShell :
```powershell
Invoke-RestMethod http://localhost:8080/api/categories
```

---

## 🆘 Problèmes Courants

### Erreur : "Port 8080 already in use"
Le port est déjà utilisé. Trouvez et tuez le processus :
```powershell
netstat -ano | findstr :8080
taskkill /PID <numéro_du_processus> /F
```

### Erreur : "JAVA_HOME not set"
Configurez JAVA_HOME :
```powershell
# Trouver Java
where java

# Définir JAVA_HOME (exemple, ajustez le chemin)
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
```

### L'application démarre mais pas de données
Vérifiez les logs pour voir si DataInitializer s'est exécuté.
Recherchez : "Données de test initialisées avec succès!"

---

## 📌 Recommandation

**Pour un test rapide :** Utilisez IntelliJ IDEA (Option 2) ou VS Code (Option 4)

**Pour un usage professionnel :** Installez Maven (Option 1)

---

## 🎯 Une Fois l'Application Démarrée

Lancez les tests :
```powershell
.\test-api.ps1
```

Ou ouvrez dans le navigateur :
- http://localhost:8080/api/categories
- http://localhost:8080/api/products
- http://localhost:8080/h2-console

