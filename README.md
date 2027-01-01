# TP21 — Microservices avec WebClient

## Architecture
Eureka (8761), SERVICE-CLIENT (8081), SERVICE-CAR (8082). Deux bases H2 indépendantes. Le service voiture enrichit les réponses avec les informations client via WebClient et le nom logique Eureka.

## Démarrage
Java 17+, Maven. Dans chaque module, ouvrir un terminal et exécuter `mvn spring-boot:run` dans l'ordre suivant : eureka-server, service-client, service-car.
Vérifier les services sur http://localhost:8761. 

## Tests
Exécuter `.\test-api.ps1` après le démarrage. Le script crée un client et une voiture liée, puis vérifie la réponse enrichie.
- GET et POST /api/clients
- GET, PUT et DELETE /api/clients/{id}
- GET et POST /api/cars
- GET /api/cars/{id}

## Captures

Compilation non vérifiée : dépendances Maven absentes du cache hors ligne.

Sortie réelle : [compilation.txt](screenshots/compilation.txt).

![Capture du code et de la vérification](screenshots/verification.png)
