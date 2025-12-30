# Migration de Eureka vers Consul

Ce projet démontre la migration d'une architecture microservices basée sur **Netflix Eureka** vers **HashiCorp Consul**. Il comprend trois microservices interconnectés et une passerelle API.

![Architecture](scann/architecture.png)

## 🏗️ Architecture du Projet

Le projet est composé des services suivants :

| Service | Port | Description |
| :--- | :--- | :--- |
| **Service Client** | `8088` | Gestion des clients (MySQL). |
| **Service Voiture** | `8082` | Gestion des voitures (MySQL). |
| **Gateway** | `8888` | Passerelle API (Spring Cloud Gateway). |
| **Consul** | `8500` | Découverte de services et configuration (Docker). |
| **MySQL** | `3309` | Base de données relationnelle (Docker). |

## 🚀 Démarrage Rapide

### Prérequis
- Java 17
- Maven
- Docker & Docker Compose

### Lancement

1.  **Cloner le dépôt :**
    ```bash
    git clone https://github.com/votre-user/TP-23-Migration-de-Eureka-vers-Consul.git
    cd TP-23-Migration-de-Eureka-vers-Consul
    ```

2.  **Construire les services :**
    ```bash
    cd Client && mvn clean package -DskipTests
    cd ../Voiture && mvn clean package -DskipTests
    cd ../Gateway && mvn clean package -DskipTests
    cd ..
    ```

3.  **Démarrer l'infrastructure et les services :**
    ```bash
    docker-compose up -d --build
    ```

4.  **Vérifier l'état :**
    ```bash
    docker-compose ps
    ```

## 🧪 Tests et Vérification

### Consul UI
Accédez à l'interface Consul pour voir les services enregistrés :
[http://localhost:8500](http://localhost:8500)

### Endpoints API
Vous pouvez accéder aux services via la Gateway (Port 8888) :

- **Lister les clients :**  
  `GET http://localhost:8888/clients`

- **Lister les voitures :**  
  `GET http://localhost:8888/voitures`

- **Accès direct :**
  - Clients : `http://localhost:8088/clients`
  - Voitures : `http://localhost:8082/voitures`

## 🛠️ Stack Technique
- **Framework :** Spring Boot 3.2
- **Service Discovery :** Spring Cloud Consul
- **API Gateway :** Spring Cloud Gateway
- **Database :** MySQL 8
- **Containerization :** Docker

## 📝 Auteur
Projet réalisé dans le cadre du TP de migration vers Consul.
