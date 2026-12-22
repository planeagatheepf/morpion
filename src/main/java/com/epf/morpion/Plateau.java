package com.epf.morpion;

/**
 * La grille de 3 x 3 cases du morpion.
 * Une case vide contient le caractere ' '.
 */
public class Plateau {

    private final char[][] cases = new char[3][3];

    public Plateau() {
        for (int ligne = 0; ligne < 3; ligne++) {
            for (int colonne = 0; colonne < 3; colonne++) {
                cases[ligne][colonne] = ' ';
            }
        }
    }

    /** Renvoie le contenu d'une case. */
    public char getCase(int ligne, int colonne) {
        return cases[ligne][colonne];
    }

    /**
     * Place le symbole dans la case si elle existe et qu'elle est vide.
     * Renvoie false si le coup est impossible.
     */
    public boolean jouer(int ligne, int colonne, char symbole) {
        if (ligne < 0 || ligne > 2 || colonne < 0 || colonne > 2) {
            return false;
        }
        if (cases[ligne][colonne] != ' ') {
            return false;
        }
        cases[ligne][colonne] = symbole;
        return true;
    }

    /** Affiche la grille avec les numeros de lignes et de colonnes. */
    public void afficher() {
        System.out.println("    1   2   3");
        for (int ligne = 0; ligne < 3; ligne++) {
            System.out.println((ligne + 1) + "   " + cases[ligne][0] + " | " + cases[ligne][1] + " | " + cases[ligne][2]);
            if (ligne < 2) {
                System.out.println("   ---+---+---");
            }
        }
    }
}
