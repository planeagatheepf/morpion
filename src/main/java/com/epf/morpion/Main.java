package com.epf.morpion;

import java.util.Scanner;

/**
 * Partie de morpion a deux joueurs, au clavier.
 * A la fin d'une partie, on peut en rejouer une nouvelle.
 */
public class Main {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        System.out.println("=== Morpion ===");
        System.out.println("Pour jouer, tapez le numero de ligne puis de colonne (ex : 2 3).");

        boolean rejouer = true;
        while (rejouer) {
            jouerPartie(clavier);
            System.out.print("Voulez-vous rejouer ? (o/n) : ");
            rejouer = clavier.hasNext() && clavier.next().equalsIgnoreCase("o");
        }
        System.out.println("Au revoir !");
    }

    /** Joue une partie complete, jusqu'a la victoire ou au match nul. */
    static void jouerPartie(Scanner clavier) {
        Plateau plateau = new Plateau();
        Joueur[] joueurs = {new Joueur("Joueur 1", 'X'), new Joueur("Joueur 2", 'O')};
        int tour = 0;

        while (true) {
            plateau.afficher();
            Joueur joueur = joueurs[tour % 2];
            System.out.print(joueur.getNom() + " (" + joueur.getSymbole() + "), votre coup : ");
            if (!clavier.hasNextInt()) {
                return;   // fin de l'entree : on quitte la partie
            }
            int ligne = clavier.nextInt() - 1;
            if (!clavier.hasNextInt()) {
                return;
            }
            int colonne = clavier.nextInt() - 1;

            if (!plateau.jouer(ligne, colonne, joueur.getSymbole())) {
                System.out.println("Coup impossible, recommencez.");
                continue;
            }
            if (Regles.aGagne(plateau, joueur.getSymbole())) {
                plateau.afficher();
                System.out.println(joueur.getNom() + " a gagne !");
                return;
            }
            if (Regles.estPlein(plateau)) {
                plateau.afficher();
                System.out.println("Match nul !");
                return;
            }
            tour++;
        }
    }
}
