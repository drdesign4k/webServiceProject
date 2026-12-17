# Backend — API de gestion scolaire

API REST Spring Boot pour gérer les classes, enseignants, élèves, matières et notes. Les données sont stockées dans MySQL via Spring Data JPA et Hibernate.

## Prérequis

- Java 17
- Maven 3.6 ou plus récent
- MySQL disponible sur le port `3306` (XAMPP convient pour le développement local)

## Configuration de la base

La configuration par défaut est adaptée à une installation XAMPP locale :

- URL : `jdbc:mysql://localhost:3306/gestion_ecole_sddi`
- utilisateur : `root`
- mot de passe : vide

Les valeurs sont configurables sans modifier les sources :

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/gestion_ecole_sddi?createDatabaseIfNotExist=true&serverTimezone=UTC"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "votre-mot-de-passe"
```

Si MySQL ne crée pas automatiquement la base, créez `gestion_ecole_sddi` depuis phpMyAdmin. `spring.jpa.hibernate.ddl-auto=update` met à jour le schéma pendant le développement; privilégiez des migrations explicites pour un déploiement en production.

## Lancer l’API

Depuis le dossier `backend/` :

```powershell
mvn spring-boot:run
```

L’API écoute par défaut sur `http://localhost:8080`.

## Routes principales

| Ressource | Routes |
| --- | --- |
| Classes | `/api/classes`, `/api/classes/{id}/etudiants`, `/api/classes/{id}/matieres` |
| Enseignants | `/api/enseignants`, `/api/enseignants/{id}/matieres` |
| Élèves | `/api/etudiants`, `/api/etudiants/{id}/notes`, `/api/etudiants/{id}/moyenne` |
| Matières | `/api/matieres`, `/api/matieres/{id}/notes` |
| Notes | `/api/notes` |

Les ressources prennent en charge les opérations CRUD selon leurs routes définies dans `src/main/java/sddi/rest/`.

## Règles de suppression

- La suppression d’un enseignant détache d’abord ses matières; les matières et leurs notes sont conservées.
- Une classe ne peut pas être supprimée tant qu’elle contient des élèves ou des matières.
- Un élève ou une matière avec des notes ne peut pas être supprimé.
- Ces conflits renvoient le statut HTTP `409`; une ressource inexistante renvoie `404`.

Les contrôleurs délèguent les règles métier aux services (`sddi.metier`), qui accèdent aux données par les repositories (`sddi.repository`).
