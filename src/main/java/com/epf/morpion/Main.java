package com.epf.morpion;

import java.util.Scanner;

/**
 * Partie de morpion a deux joueurs, au clavier.
 */
public class Main {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        Plateau plateau = new Plateau();
        Joueur[] joueurs = {new Joueur("Joueur 1", 'X'), new Joueur("Joueur 2", 'O')};
        int tour = 0;

        System.out.println("=== Morpion ===");
        System.out.println("Pour jouer, tapez le numero de ligne puis de colonne (ex : 2 3).");

        while (true) {
            plateau.afficher();
            Joueur joueur = joueurs[tour % 2];
            System.out.print(joueur.getNom() + " (" + joueur.getSymbole() + "), votre coup : ");
            if (!clavier.hasNextInt()) {
                return;   // fin de l'entree : on quitte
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
