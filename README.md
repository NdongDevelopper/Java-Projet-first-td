# Java-projet-TD : API REST de gestion de commandes

| | |
|---|---|
| **Auteur** | [Assane NDONG] |
| **Formation / Groupe** | [Master 1 ingénierie  logicielle ] |
| **Module** | [PROJET opérationnel ] |
| **Enseignant** | [DAOUDA THERA] |
| **Date de rendu** | [07/12/2026] |
| **Mail** | assane.ndong1@unchk.edu.sn |
  INE : 05692320211

## 1. Objectif

Ce projet est un devoir qui consiste à modéliser et à exposer, sous forme d'**API REST**, un système simple de **gestion de commandes** : des clients passent des commandes, chaque commande contient des lignes de détail, et chaque ligne concerne un produit.

Le modèle de données suit le diagramme de classes fourni lors du TD (Client, Order, order_details, Product).

## Modele de donnees

| Entite | Champs | Relations |
|---|---|---|
| Client | id, firstname, lastname, email | 1 client -> * commandes |
| Order (table `orders`) | id, date, quantity, totalPrice | * commandes -> 1 client ; 1 commande -> * lignes |
| OrderDetails (table `order_details`) | id, prix, quantite | * lignes -> 1 commande ; * lignes -> 1 produit |
| Product | id, name, price | 1 produit -> * lignes |

## Prerequis

- JDK 21
- MySQL demarre sur `localhost:3306` (`brew services start mysql`)
- IntelliJ IDEA (le plugin Lombok est inclus dans les versions recentes)

## Ouvrir dans IntelliJ IDEA

1. **File > Open...** puis choisissez le dossier `Java-projet-TD` (celui qui contient `pom.xml`).
2. Cliquez sur **Trust Project** et attendez la fin du chargement de Maven (barre de progression en bas a droite).
3. **File > Project Structure > Project** : SDK **21**.
4. Verifiez **Settings > Build, Execution, Deployment > Compiler > Annotation Processors** : *Enable annotation processing* doit etre coche (necessaire pour Lombok).

## Configuration

Fichier `src/main/resources/application.properties` :

- base : `commandes_db` (creee automatiquement)
- utilisateur : `root`
- mot de passe : `Passe123` -> ## Tester avec Postman

1. Postman > **Import** > choisissez `postman/Java-projet-TD.postman_collection.json`.
2. L'application doit tourner.
3. Executez les dossiers dans l'ordre 1 a 5. Les identifiants crees sont enregistres automatiquement dans les variables de la collection (`clientId`, `productId`, `orderId`, `detailId`), donc il n'y a rien a recopier a la main.
4. Vous pouvez aussi utiliser le **Collection Runner** pour tout lancer d'un coup.

## Endpoints

| Methode | URL | Description |
|---|---|---|
| GET | /api/clients | Liste des clients |
| GET | /api/clients/{id} | Un client |
| GET | /api/clients/{id}/orders | Commandes d'un client |
| POST | /api/clients | Creer un client |
| PUT | /api/clients/{id} | Modifier un client |
| DELETE | /api/clients/{id} | Supprimer un client |
| GET/POST/PUT/DELETE | /api/products, /api/products/{id} | CRUD produits |
| GET/POST/PUT/DELETE | /api/orders, /api/orders/{id} | CRUD commandes |
| GET/POST/PUT/DELETE | /api/order-details, /api/order-details/{id} | CRUD lignes de commande |
| GET | /api/order-details/by-order/{orderId} | Lignes d'une commande |



<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/b4d804a0-2cbd-47a8-837e-629e43ea50eb" />

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/78b4f0ac-25c3-44d7-aaea-19829a86c9e7" />  COMMANDE D'UN CLIENT

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/23439440-7601-4cfa-adbf-6aae182d30f5" />

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/ae323a2a-75ad-4f07-bdac-3a1f4006b789" />  MODIFICATION D'UN MAIL

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/ba1941fe-0e82-4c3b-987d-caf13ba3639a" /> AJOUTER UN PRODUIT

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/68882ffe-e79d-4064-aa9b-ab24e91564b7" /> INFORMATION SUR UN PRODUIT

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/e90b22d7-c22a-4373-af63-7e0f9e2c76f7" /> COMMANDE D'UN PRODUIT

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/a045e10a-7768-46b0-bf90-aa3c409957f7" /> LIRE LES COMMANDES AVEC UNN ID

<img width="1280" height="756" alt="image" src="https://github.com/user-attachments/assets/26cb5e63-f2b6-4c2c-96fe-c9ad37f3af11" /> MODIFICATION D'UN ORDER( COMMANDE)











### Exemples de corps JSON

Client :
```json
{ "firstname": "Fatou", "lastname": "Sow", "email": "fatou.sow@example.com" }
```
Produit :
```json
{ "name": "Casque audio", "price": 25000 }
```
Commande (le client doit exister) :
```json
{ "date": "2026-12-06", "quantity": 2, "totalPrice": 50000, "client": { "id": 1 } }
```
Ligne de commande (la commande et le produit doivent exister) :
```json
{ "prix": 25000, "quantite": 2, "order": { "id": 1 }, "product": { "id": 1 } }
```

## Codes de reponse

- 200 : succes (GET, PUT)
- 201 : cree (POST)
- 204 : supprime (DELETE)
- 400 : donnees manquantes (ex. client absent dans une commande)
- 404 : identifiant introuvable
- 409 : suppression impossible car l'element est utilise ailleurs (ex. client qui a des commandes)

## Structure

```
src/main/java/com/assane/springboot/
├── JavaProjetTdApplication.java
├── config/DataInitializer.java
├── controller/   (API REST)
├── exception/    (gestion des erreurs)
├── model/        (entites JPA + Lombok)
├── repository/   (acces a la base)
└── service/      (logique metier)
```

