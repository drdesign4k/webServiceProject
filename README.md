# Gestion scolaire

Monorepo pour une application de gestion scolaire :

- `backend/` : API REST Spring Boot, Java 17, Spring Data JPA et MySQL.
- `frontend/` : application Flutter.

Le frontend Flutter est un squelette de départ; il n’est pas encore connecté à l’API.

## Prérequis

- Java 17
- Maven 3.6 ou plus récent
- MySQL (par exemple via XAMPP), démarré sur le port `3306`
- Flutter et Dart

## Démarrer le backend

1. Démarrez MySQL dans XAMPP.
2. Dans PowerShell, depuis la racine du dépôt :

```powershell
Set-Location .\backend
mvn spring-boot:run
```

Par défaut, le backend utilise la base `gestion_ecole_sddi`, l’utilisateur MySQL `root` et un mot de passe vide, configuration courante de XAMPP en local. Les paramètres peuvent être remplacés par les variables d’environnement `DB_URL`, `DB_USERNAME` et `DB_PASSWORD`. Voir [backend/README.md](./backend/README.md).

L’API est disponible à `http://localhost:8080/api`.

## Démarrer Flutter

Dans un autre terminal :

```powershell
Set-Location .\frontend
flutter pub get
flutter run
```

Sur l’émulateur Android, `localhost` désigne l’émulateur lui-même. Pour joindre le backend sur l’ordinateur hôte, utilisez généralement `10.0.2.2` comme nom d’hôte.

## Dépôt Git et push

Le dépôt local est initialisé sur la branche `main`. Pour le relier à un dépôt distant GitHub :

```powershell
git remote add origin https://github.com/<utilisateur-ou-organisation>/<nom-du-depot>.git
git push -u origin main
```

Remplacez les éléments entre chevrons par l’URL du dépôt distant créé dans GitHub.
