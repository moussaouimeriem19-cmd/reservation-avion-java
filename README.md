# ✈️ Application de Réservation de Billets d'Avion (Java)
> **Contexte :** Travail pratique (TP) réalisé dans le cadre de ma formation en apprentissage à l'**INSFP Didouche Mourad Annaba**.
Application de gestion et de réservation de vols développée en **Java** avec une base de données **MySQL (XAMPP)**.

## 🛠️ Technologies utilisées
- **Langage :** Java (POO & JDBC)
- **Base de données :** MySQL (via XAMPP)
- **Dépendance requise :** Connecteur JDBC MySQL (`mysql-connector-j`)

## ✨ Fonctionnalités principales
- Connexion utilisateur (`ConnexionUtilisateur.java`)
- Consultation des vols disponibles (`AfficherVols.java`)
- Ajout d'un client (`AjouterClient.java`)
- Ajout, modification, annulation et affichage des réservations (`AjouterReservation.java`, `ModifierReservation.java`, `AnnulerReservation.java`, `AfficherReservations.java`)
- Menu principal en ligne de commande (`MenuReservation.java`)

## 🚀 Installation et lancement
1. Démarrer **Apache** et **MySQL** dans **XAMPP**.
2. Créer la base de données `reservation_avion` dans **phpMyAdmin** (et y importer les tables SQL si nécessaire).
3. Télécharger et ajouter le **connecteur JDBC MySQL** (`mysql-connector-j-*.jar`) au classpath du projet (ou dans le dossier `lib/`).
4. Vérifier les identifiants de connexion dans `ConnexionDB.java` (`localhost:3306/reservation_avion`, `root`, mot de passe vide par défaut).
5. Compiler et exécuter `MenuReservation.java` (ou `test.java`).

## 📸 Capture d'écran
![Capture d'écran de l'application](image.png)
