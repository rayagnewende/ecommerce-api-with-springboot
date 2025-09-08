🛒 E-commerce API – Spring Boot

 Description

E-commerce API développée avec Spring Boot permettant la gestion des utilisateurs, produits, commandes et paiements.
L’objectif est de fournir une solution robuste, sécurisée et extensible pour la gestion d’une boutique en ligne.

 Fonctionnalités principales

 
✅ Gestion des utilisateurs (inscription, connexion, rôles, JWT Auth)
✅ Gestion des produits (CRUD, catégories, recherche, filtres)
✅ Gestion du panier et des commandes
✅ Intégration de paiement (ex: Stripe ou PayPal)
✅ Documentation interactive avec Swagger / OpenAPI
✅ Séparation claire : DTOs, Services, Repositories
✅ Tests unitaires et d’intégration avec JUnit + Mockito

 Technologies utilisées : 
 
Backend : Spring Boot 3, Spring Data JPA, Spring Security
Base de données : PostgreSQL (ou MySQL)
ORM : Hibernate
Gestion des dépendances : Maven
Logs : SLF4J + Logback
Tests : JUnit 5, Mockito, Testcontainers
Containerisation : Docker, Docker Compose
CI/CD : GitHub Actions

📂 Structure du projet

ecommerce-api/
 ├── src/main/java/com/example/ecommerce/
 │    ├── config/    # Endpoints REST
 │    ├── controller/       # Logique métier
 │    ├── exceptions/    
 │    ├── model/         # Entités JPA
 │    ├── payload/           # Objets de transfert
 │    ├── repository/        # Configurations (sécurité, swagger, etc.)
 │    ├── service/        
 │    └── RealEcomApplication.java
 │
 ├── src/main/resources/
 │    ├── application.properties.yml    # Configuration
 │    └── static/ , templates/ 
 │
 ├── src/test/java/...       # Tests unitaires & intégration
 ├── pom.xml                 # Dépendances Maven
 └── README.md

 
Installation et exécution

1. Prérequis

Java 17+
Maven 3+
PostgreSQL ou MySQL installé (ou Docker)
3. Cloner le projet
git clone https://github.com/<ton-username>/ecommerce-api.git
cd ecommerce-api
