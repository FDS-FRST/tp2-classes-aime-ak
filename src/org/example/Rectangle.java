package org.example;

public class Rectangle {
    private int longueur;
    private int largeur;

    // Constructeur par défaut
    public Rectangle() {
        this.longueur = 12;   // valeurs par défaut
        this.largeur = 7;
    }

    // Constructeur avec paramètres
    public Rectangle(int longueur, int largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    // Getters et setters
    public int getLongueur() {
        return longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    // Méthode surface
    public int surface() {
        return longueur * largeur;
    }

    // Méthode périmètre
    public int perimetre() {
        return 2 * (longueur + largeur);
    }
}