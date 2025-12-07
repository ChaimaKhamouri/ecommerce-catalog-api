# Guide d'Installation de Maven sur Windows

## 📥 Étape 1 : Télécharger Maven

1. Ouvrez votre navigateur et allez sur :
   ```
   https://maven.apache.org/download.cgi
   ```

2. Dans la section **"Files"**, téléchargez :
   ```
   apache-maven-3.9.6-bin.zip
   ```
   (ou la version la plus récente disponible)

3. Le fichier sera téléchargé dans votre dossier **Téléchargements**

---

## 📂 Étape 2 : Extraire Maven

1. Ouvrez votre dossier **Téléchargements**

2. Clic droit sur `apache-maven-3.9.6-bin.zip` → **Extraire tout...**

3. Choisissez comme destination :
   ```
   C:\Program Files\Apache\
   ```

4. Après extraction, vous devriez avoir :
   ```
   C:\Program Files\Apache\apache-maven-3.9.6\
   ```

5. **OPTIONNEL** : Renommez le dossier pour simplifier :
   ```
   C:\Program Files\Apache\apache-maven-3.9.6\  →  C:\Program Files\Apache\maven\
   ```

---

## 🔧 Étape 3 : Configurer les Variables d'Environnement

### Méthode A : Interface Graphique (Plus Simple)

1. **Ouvrir les Paramètres Système**
   - Appuyez sur `Windows + Pause` (ou `Windows + X` puis Système)
   - OU : Clic droit sur "Ce PC" → Propriétés

2. **Accéder aux Variables d'Environnement**
   - Cliquez sur "Paramètres système avancés"
   - Cliquez sur le bouton "Variables d'environnement..."

3. **Créer MAVEN_HOME** (Variables système)
   - Dans la section "Variables système" (en bas)
   - Cliquez sur "Nouvelle..."
   - Nom de la variable : `MAVEN_HOME`
   - Valeur de la variable : `C:\Program Files\Apache\maven`
   - Cliquez "OK"

4. **Ajouter Maven au PATH**
   - Dans "Variables système", trouvez la variable `Path`
   - Sélectionnez-la et cliquez "Modifier..."
   - Cliquez "Nouveau"
   - Ajoutez : `%MAVEN_HOME%\bin`
   - Cliquez "OK"

5. **Valider**
   - Cliquez "OK" sur toutes les fenêtres ouvertes

### Méthode B : PowerShell (Alternative)

Si vous préférez utiliser PowerShell (en tant qu'administrateur) :

```powershell
# Définir MAVEN_HOME de manière permanente
[System.Environment]::SetEnvironmentVariable('MAVEN_HOME', 'C:\Program Files\Apache\maven', 'Machine')

# Ajouter Maven au PATH
$currentPath = [System.Environment]::GetEnvironmentVariable('Path', 'Machine')
$newPath = $currentPath + ';%MAVEN_HOME%\bin'
[System.Environment]::SetEnvironmentVariable('Path', $newPath, 'Machine')
```

---

## ✅ Étape 4 : Vérifier l'Installation

1. **Fermer TOUS les terminaux PowerShell ouverts** (important!)

2. **Ouvrir un NOUVEAU terminal PowerShell**

3. **Tester Maven** :
   ```powershell
   mvn -version
   ```

4. **Résultat attendu** :
   ```
   Apache Maven 3.9.6 (xxxxxxxxx)
   Maven home: C:\Program Files\Apache\maven
   Java version: 21.0.9, vendor: Oracle Corporation
   Java home: C:\Program Files\Java\jdk-21
   Default locale: fr_FR, platform encoding: UTF-8
   OS name: "windows 10", version: "10.0", arch: "amd64"
   ```

---

## 🚀 Étape 5 : Démarrer l'Application

Maintenant que Maven est installé, lancez votre application :

```powershell
cd c:\Users\HP\ecommerce-catalog-api
mvn spring-boot:run
```

Vous devriez voir :
```
[INFO] Scanning for projects...
[INFO] 
[INFO] ------------------< com.ecommerce:catalog-api >------------------
[INFO] Building E-Commerce Catalog API 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
...
Started CatalogApiApplication in X.XXX seconds
Initialisation des données de test...
Données de test initialisées avec succès!
```

---

## 🆘 Problèmes Courants

### Problème 1 : "mvn : Le terme 'mvn' n'est pas reconnu"

**Solution** :
1. Vérifiez que vous avez **fermé et rouvert** PowerShell après la configuration
2. Vérifiez le chemin dans les variables d'environnement :
   ```powershell
   $env:Path -split ';' | Select-String maven
   ```
3. Vérifiez que le fichier existe :
   ```powershell
   Test-Path "C:\Program Files\Apache\maven\bin\mvn.cmd"
   ```

### Problème 2 : "JAVA_HOME is not set"

**Solution** :
```powershell
# Trouver Java
$javaPath = (Get-Command java).Source
Write-Host "Java trouvé à : $javaPath"

# Définir JAVA_HOME (ajustez le chemin selon votre installation)
[System.Environment]::SetEnvironmentVariable('JAVA_HOME', 'C:\Program Files\Java\jdk-21', 'Machine')
```

### Problème 3 : Permission refusée lors de l'extraction

**Solution** :
- Extrayez d'abord dans `C:\Users\HP\Downloads\maven`
- Puis déplacez le dossier vers `C:\Program Files\Apache\`
- OU exécutez l'explorateur en tant qu'administrateur

### Problème 4 : Maven fonctionne mais pas spring-boot:run

**Solution** :
```powershell
# Nettoyer et recompiler
cd c:\Users\HP\ecommerce-catalog-api
mvn clean install
mvn spring-boot:run
```

---

## 📋 Checklist Complète

- [ ] Maven téléchargé (apache-maven-3.9.x-bin.zip)
- [ ] Extrait dans C:\Program Files\Apache\maven
- [ ] Variable MAVEN_HOME créée
- [ ] Maven ajouté au PATH
- [ ] Terminal PowerShell redémarré
- [ ] `mvn -version` fonctionne
- [ ] Application démarre avec `mvn spring-boot:run`

---

## 🎯 Commandes Maven Utiles

Une fois Maven installé, voici les commandes principales :

```powershell
# Compiler le projet
mvn compile

# Nettoyer et compiler
mvn clean install

# Lancer l'application
mvn spring-boot:run

# Lancer les tests (quand vous en aurez)
mvn test

# Créer le fichier JAR
mvn package

# Voir les dépendances
mvn dependency:tree
```

---

## 💡 Configuration Optionnelle

### Accélérer les Téléchargements Maven

Créez ou éditez le fichier :
```
C:\Users\HP\.m2\settings.xml
```

Contenu :
```xml
<settings>
  <mirrors>
    <mirror>
      <id>aliyun</id>
      <mirrorOf>central</mirrorOf>
      <name>Aliyun Maven Mirror</name>
      <url>https://maven.aliyun.com/repository/central</url>
    </mirror>
  </mirrors>
</settings>
```

---

## ✨ Prochaines Étapes

Après l'installation de Maven :

1. **Démarrer l'application** :
   ```powershell
   cd c:\Users\HP\ecommerce-catalog-api
   mvn spring-boot:run
   ```

2. **Tester l'API** (dans un autre terminal) :
   ```powershell
   .\test-api.ps1
   ```

3. **Accéder aux endpoints** :
   - http://localhost:8080/api/categories
   - http://localhost:8080/api/products
   - http://localhost:8080/h2-console

---

Bonne installation ! 🚀

