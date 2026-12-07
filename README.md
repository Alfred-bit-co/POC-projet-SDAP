# SDAP : POC technique (Module 3 : Approvisionnement)

Preuve de concept du Système Digital d'Approvisionnement et de Paiement (UCAO-UUT).
Elle valide la chaîne API Spring Boot → PostgreSQL, avec Redis et Docker Compose.

## Prérequis

- JDK 21
- Docker Desktop (Docker Compose)
- Git
- Node.js 24 (pour le frontend, lorsqu'il sera ajouté)

## Lancer le projet

1. Copier `.env.example` en `.env`, puis choisir le mot de passe PostgreSQL.
2. Démarrer PostgreSQL 18.4 et Redis 8.8.4 :

```powershell
docker compose up -d
```

3. Démarrer l'API :

```powershell
cd sdap-poc-api
.\mvnw.cmd spring-boot:run
```

## Ports

| Service | Port hôte |
|---|---|
| API Spring Boot | 8090 |
| PostgreSQL | 9005 (5432 dans le conteneur) |
| Redis | 6379 |

## Endpoints

- `POST /api/demandes` : créer une demande d'achat
- `GET /api/demandes` : lister les demandes
- `GET /api/demandes/{id}` : consulter une demande

## Règles

- Aucun secret dans le dépôt : le fichier `.env` n'est jamais versionné.
- Schéma de base géré uniquement par Liquibase (`ddl-auto: validate`).
- Commits : `type(scope): description` (ex. `feat(appro): ajout de la demande d'achat`).