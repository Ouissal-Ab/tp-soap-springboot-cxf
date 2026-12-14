# TP : Service Web SOAP avec Spring Boot et Apache CXF

## Objectif

Créer un service web SOAP avec Spring Boot et Apache CXF pour gérer des comptes bancaires (lister, chercher, créer, supprimer), avec une base de données H2, puis tester le service avec Postman.

## Captures

### 1. Base de données H2
La table COMPTE contient les 3 comptes ajoutés au démarrage.
![H2](Screenshots/Image1.png)

### 2. Service SOAP publié
Le service est disponible  avec ses 4 opérations.
![Services](Screenshots/Image2.png)

### 3. WSDL
Le fichier WSDL est généré automatiquement par Apache CXF.
![WSDL](Screenshots/Image3.png)

### 4. getComptes
Affiche la liste de tous les comptes.
![getComptes](Screenshots/Image4.png)

### 5. getCompteById
Affiche le compte avec l'id 1.
![getCompteById](Screenshots/Image5.png)

### 6. deleteCompte (true)
Le compte 2 est supprimé, donc la réponse est true.
![deleteCompte true](Screenshots/Image6.png)

### 7. deleteCompte (false)
Le compte 2 n'existe plus, donc la réponse est false.
![deleteCompte false](Screenshots/Image7.png)

### 8. Tests JUnit
Les 2 tests de SoapServiceTest passent avec succès.
![Tests](Screenshots/Image8.png)