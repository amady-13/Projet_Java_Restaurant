package fr.amady.tp.model;

public class LigneCommande {
    public int id;
    public int id_commande;
    public int id_produit;
    public int quantite;
    public double sous_total;

    public LigneCommande() {}

    public LigneCommande(int i, int ic, int ip, int q, double st) {
        this.id = i;
        this.id_commande = ic;
        this.id_produit = ip;
        this.quantite = q;
        this.sous_total = st;
    }
}