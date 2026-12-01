1-groupId : identifie le groupe ou l'organisation auquel appartient le projet.
artifactId : représente le nom du projet.
version : indique la version du projet.

2Maven stocke les dépendances dans son dépôt local.
Chemin sous Windows :
C:\Users\j\.m2\repository\com\mysql\mysql-connector-j\9.1.0\mysql-connector-j-9.1.0.jar

3La dépendance protobuf-java peut apparaître dans l'arbre des dépendances.
Elle est ajoutée automatiquement parce que MySQL Connector/J utilise cette bibliothèque pour certaines
fonctionnalités de communication et de traitement des données.
C'est une dépendance transitive.

4Le dossier target contient les fichiers générés pendant la compilation, notamment les fichiers .class et les ressources copiées.
Il ne faut pas le pousser sur GitHub parce qu'il peut être régénéré automatiquement avec Maven.
On l'exclut avec le fichier .gitignore.
Partie 2 – Connexion JDBC

5Si MySQL est arrêté, Java ne peut pas établir la connexion avec le serveur.
Une exception de type SQLException est déclenchée.
Si le mot de passe est incorrect, MySQL refuse la connexion et affiche une erreur d'accès refusé (Access denied).

6Le programme ne trouve plus le pilote JDBC de MySQL.
La connexion échoue généralement avec le message :No suitable driver found
Cette erreur apparaît parce que le pilote nécessaire pour communiquer avec MySQL est absent.

7Parce que les personnes qui accèdent au dépôt pourraient récupérer le mot de passe et se connecter à la base de données.
Cela représente un risque pour la sécurité des données.
Il faut protéger les informations confidentielles et utiliser des variables d'environnement ou un fichier exclu de Git.
Partie 3 – CREATE TABLE

8Cette instruction permet de supprimer la table si elle existe déjà avant de la recréer.
Sans cette instruction, le deuxième lancement provoquera une erreur parce que la table existe déjà.

9Parce que SHOW COLUMNS retourne des résultats sous forme de lignes.
executeQuery() permet de récupérer ces résultats dans un objet ResultSet.
executeUpdate() est destiné aux opérations qui modifient la base de données.
Partie 4 – INSERT

10MySQL refuse l'insertion parce que le numéro existe déjà dans la table et constitue une clé primaire.
Une exception SQLIntegrityConstraintViolationException est déclenchée.
Le message indique généralement :
Duplicate entry '771234567' for key 'compte.PRIMARY'

11La requête SQL peut provoquer une erreur de syntaxe parce que le nom contient une apostrophe.
L'apostrophe ferme prématurément la chaîne de caractères dans la requête SQL.
Pour éviter ce problème, il faut utiliser les requêtes préparées (PreparedStatement).

