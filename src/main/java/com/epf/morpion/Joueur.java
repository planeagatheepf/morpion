package com.epf.morpion;

/**
 * Un joueur : son nom et son symbole (X ou O).
 */
public class Joueur {

    private final String nom;
    private final char symbole;

    public Joueur(String nom, char symbole) {
        this.nom = nom;
        this.symbole = symbole;
    }

    public String getNom() {
        return nom;
    }

    public char getSymbole() {
        return symbole;
    }
}
