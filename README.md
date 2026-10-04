# 🏢 Réservation de Salles

> Application Java en console pour gérer des salles et leurs réservations, construite avec **Jakarta Persistence** et **Hibernate 6** : architecture en couches, validation des données, cache de second niveau et rapport de performance.

![Java](https://img.shields.io/badge/Java-17-orange)
![Hibernate](https://img.shields.io/badge/Hibernate-6.4.4-59666C)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![H2](https://img.shields.io/badge/DB-H2-blue)

## 📌 Présentation

Ce projet implémente un système de réservation de salles et sert de terrain d'expérimentation pour les concepts avancés d'Hibernate : mapping objet-relationnel, validation des entités, cache de second niveau et mesure des performances.

## ✨ Fonctionnalités

L'application se pilote depuis un **menu console** :

| Option | Action |
|---|---|
| 1 | Initialiser un jeu de données de test (`DataInitializer`) |
| 2 | Exécuter les scénarios de test (`TestScenarios`) |
| 3 | Script de migration vers une base externe MySQL (simulation depuis le menu) |
| 4 | Générer un rapport de performance (`PerformanceReport`) |
| 5 | Quitter |

Fonctionnalités techniques :
- Gestion des **salles** et des **réservations** via des couches Repository et Service
- Validation déclarative des entités avec Jakarta Validation
- Cache de second niveau Hibernate (JCache + Caffeine)
- Mesure des performances de l'application

## 🛠️ Stack technique

| Domaine | Technologie |
|---|---|
| Langage | Java 17 |
| Persistance | Jakarta Persistence 3.1, Hibernate ORM 6.4.4 |
| Validation | Jakarta Validation 3.0, Hibernate Validator 8.0 |
| Cache | Hibernate JCache + Caffeine |
| Base de données | H2 (en mémoire) |
| Logs | SLF4J + Logback |
| Build | Maven |

## 🏗️ Architecture

Le projet suit une architecture en couches :

```
com.example
├── App.java            # Point d'entrée : menu console
├── repository/         # Accès aux données (SalleRepository, ReservationRepository + implémentations)
├── service/            # Logique métier (SalleService, ReservationService + implémentations)
├── test/               # Scénarios de test (TestScenarios)
└── util/               # DataInitializer, PerformanceReport
```

L'unité de persistance s'appelle `gestion-reservations` (configurée dans `persistence.xml`).

## 🚀 Lancer le projet

### Prérequis
- Java 17 ou supérieur
- Maven 3.8+

### Exécution

```bash
# 1. Cloner le dépôt
git clone https://github.com/safaaOUARD/Reservation_salles.git
cd Reservation_salles

# 2. Compiler et générer le JAR avec toutes les dépendances
mvn clean package

# 3. Lancer l'application
java -jar target/reservation-salles-1.0-SNAPSHOT-jar-with-dependencies.jar
```

Au lancement, choisis d'abord l'option **1** (données de test), puis **2** (scénarios) ou **4** (rapport de performance). La base H2 étant en mémoire, aucune installation n'est nécessaire.

## 🧠 Concepts mis en pratique

- Mapping objet-relationnel avec JPA / Hibernate 6
- Pattern **Repository** et couche **Service**
- Validation des entités avec Hibernate Validator
- **Cache de second niveau** (JCache + Caffeine) et mesure de son impact sur les performances
- Scénarios de test et jeu de données automatisés
- Packaging d'un JAR exécutable avec `maven-assembly-plugin`

## 🔭 Améliorations possibles

- Exposer une API REST avec Spring Boot
- Ajouter des tests automatisés JUnit
- Passer à MySQL ou PostgreSQL avec Docker Compose
- Ajouter une interface web

## 👤 Auteure

**Safaa OUARD** — Étudiante ingénieure en Systèmes d'Information et de Communication, ENSA El Jadida
[GitHub](https://github.com/safaaOUARD)
