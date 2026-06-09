# Gestion des Étudiants — Spring Boot + JWT

API REST pour la gestion des étudiants, des notes et des absences.
Authentification par JWT (Spring Security).

## Prérequis

- Java 17+
- Maven 3.8+

## Lancement

```bash
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`.

Base H2 en mémoire par défaut. Console : `http://localhost:8080/h2-console`
(JDBC URL : `jdbc:h2:mem:gestiondb`, user `sa`, pas de mot de passe).

Pour MySQL : `mvn spring-boot:run -Dspring-boot.run.profiles=mysql`
(ajustez `application-mysql.properties`).

Swagger UI : `http://localhost:8080/swagger-ui.html`

## Comptes de test (créés au démarrage)

| Rôle        | Login    | Mot de passe |
|-------------|----------|--------------|
| Enseignant  | prof     | password     |
| Étudiant    | etudiant | password     |

## Endpoints

### Authentification (public)

- `POST /api/auth/register` — créer un compte (rôle ETUDIANT ou ENSEIGNANT)
- `POST /api/auth/login` — se connecter, retourne `{ token, role, ... }`
- `POST /api/auth/logout`

Ajoutez `Authorization: Bearer <token>` sur les autres endpoints.

### Espace Étudiant (`ROLE_ETUDIANT`)

- `GET  /api/etudiants/me` — mon profil
- `PUT  /api/etudiants/me` — modifier email / téléphone
- `GET  /api/etudiants/me/notes`
- `GET  /api/etudiants/me/moyenne`
- `GET  /api/etudiants/me/absences`
- `GET  /api/etudiants/me/absences/count`

### Espace Enseignant (`ROLE_ENSEIGNANT`)

- `GET  /api/etudiants` — liste
- `GET  /api/etudiants/search?q=...` — recherche (nom / prénom / numéro)
- `GET  /api/etudiants/{id}`

Notes :
- `GET    /api/notes`
- `GET    /api/notes/etudiant/{id}`
- `POST   /api/notes`        body: `{ "valeur":15.0, "etudiantId":2, "moduleId":1 }`
- `PUT    /api/notes/{id}`
- `DELETE /api/notes/{id}`

Absences :
- `GET    /api/absences`
- `GET    /api/absences/etudiant/{id}`
- `POST   /api/absences`     body: `{ "date":"2026-06-01", "motif":"...", "etudiantId":2, "moduleId":1 }`
- `PUT    /api/absences/{id}`
- `DELETE /api/absences/{id}`

Modules :
- `GET    /api/modules`
- `POST   /api/modules` (enseignant)
- `DELETE /api/modules/{id}` (enseignant)

## Test rapide (curl)

```bash
# 1. Login enseignant
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"prof","password":"password"}' | jq -r .token)

# 2. Lister les étudiants
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/etudiants

# 3. Ajouter une note
curl -X POST -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"valeur":17.0,"etudiantId":2,"moduleId":1}' \
  http://localhost:8080/api/notes
```

## Structure

```
src/main/java/com/example/gestionetudiants/
├── entity/        # JPA entities (Utilisateur, Etudiant, Enseignant, Module, Note, Absence)
├── repository/    # Spring Data JPA repositories
├── dto/           # Data Transfer Objects
├── mapper/        # Entity <-> DTO converters
├── service/       # Logique métier
├── controller/    # REST controllers
├── security/      # JWT (JwtService, JwtAuthenticationFilter, UserDetailsService)
├── config/        # SecurityConfig, DataInitializer
└── exception/     # Gestion globale des erreurs
```
