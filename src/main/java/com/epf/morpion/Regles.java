package com.epf.morpion;

/**
 * Les regles du morpion : victoire et match nul.
 */
public class Regles {

    /** Renvoie true si le symbole aligne 3 cases (ligne, colonne ou diagonale). */
    public static boolean aGagne(Plateau p, char s) {
        for (int i = 0; i < 3; i++) {
            // ligne i ou colonne i
            if (p.getCase(i, 0) == s && p.getCase(i, 1) == s && p.getCase(i, 2) == s) {
                return true;
            }
            if (p.getCase(0, i) == s && p.getCase(1, i) == s && p.getCase(2, i) == s) {
                return true;
            }
        }
        // les deux diagonales
        if (p.getCase(0, 0) == s && p.getCase(1, 1) == s && p.getCase(2, 2) == s) {
            return true;
        }
        return p.getCase(0, 2) == s && p.getCase(1, 1) == s && p.getCase(2, 0) == s;
    }

    /** Renvoie true si toutes les cases sont remplies. */
    public static boolean estPlein(Plateau p) {
        for (int ligne = 0; ligne < 3; ligne++) {
            for (int colonne = 0; colonne < 3; colonne++) {
                if (p.getCase(ligne, colonne) == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
