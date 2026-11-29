# Kid Games

Programme multi-jeux pour jeunes enfants, entièrement graphique (Java Swing) : ardoise magique, exercices de calcul et jeu de questions-réponses.
Projet de formation (Concepteur Développeur d'Applications, LDNR, 2026) réalisé **en équipe** avec Git et GitLab.

## Fonctionnalités

- **Dessin** : ardoise magique avec barre d'outils (effacer, choix de la couleur)
- **Calcul** : opérations générées aléatoirement selon deux niveaux de difficulté (additions, soustractions, multiplications)
- **Question** : questions tirées au hasard dans la base de données ; la réponse est acceptée quelle que soit la casse et les accents
- **Administration** : onglet masqué, accessible par mot de passe, pour ajouter ou modifier des questions
- Le mot de passe administrateur n'est jamais stocké en clair (hachage PBKDF2)

## Stack

Java 21, Swing, MariaDB (JDBC), Maven.
Architecture en packages : `entities`, `dao`, `dbConnection`, `gui`, `hashedPwd`.

## Lancer le projet

1. Prérequis : JDK 21, Maven, une base MariaDB contenant la table des questions.
2. Copier `src/main/resources/db.properties.example` en `db.properties` et renseigner vos identifiants.
3. Copier `src/main/resources/admin.properties.example` en `admin.properties`, puis y mettre le hash de votre mot de passe administrateur (à générer avec la classe `hashedPwd.MainClass`).
4. `mvn compile exec:java` (classe principale : `main.Kid_games`).

## Remarques

- La base de données utilisée pendant la formation n'est plus accessible. Les identifiants et le hash du mot de passe administrateur ont été retirés du dépôt, y compris de l'historique : les valeurs `votre_identifiant`, `votre_mot_de_passe`, `ma_base` ou `VOTRE_HASH_ADMIN` qui apparaissent dans les anciens commits sont des valeurs d'exemple, pas un oubli.
