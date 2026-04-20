package fr.amady.tp.model;

public class Produit {
    private int id;
    private String nom;
    private double prix;
    private String categorie;

    public Produit() {}

    public Produit(int id, String nom, double prix, String categorie) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public String getCategorie() { return categorie; }

    // Setters (Indispensables pour le DAO)
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return nom + " - " + prix + " FCFA";
    }
}