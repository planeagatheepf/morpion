# Morpion (Java)

## Contexte
Projet réalisé par Agathe Plane dans le cadre du TP guidé GitHub du cours Numérique 3 (EPF, 2e année, 2026-2027).
Le but du TP est d'utiliser Git et GitHub pour sauvegarder un projet et suivre son évolution. Le projet choisi est un jeu de morpion en Java, développé dans NetBeans.

## Objectifs
- Programmer un jeu de morpion simple en Java, avec plusieurs classes.
- Utiliser Git et GitHub pour enregistrer chaque étape du développement dans un commit.
- Documenter le projet avec ce fichier README.

## Fonctionnalités réalisées
- Grille de 3 x 3 cases affichée dans la console, avec les numéros de lignes et de colonnes.
- Partie à deux joueurs sur le même clavier : le joueur 1 joue les X, le joueur 2 joue les O.
- Saisie d'un coup avec le numéro de ligne puis de colonne (par exemple « 2 3 »).
- Refus d'un coup impossible (case déjà prise ou en dehors de la grille) : le joueur rejoue.
- Détection de la victoire (3 symboles alignés sur une ligne, une colonne ou une diagonale).
- Détection du match nul quand la grille est pleine.
- Possibilité de rejouer une nouvelle partie à la fin.

## Technologies utilisées
- Java 17
- Apache NetBeans (projet Maven)
- Git et GitHub

## Lancer le jeu
- Dans NetBeans : File > Open Project, choisir le dossier du projet, puis Run.
- En ligne de commande : `mvn compile exec:java`
