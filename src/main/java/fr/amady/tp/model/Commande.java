package fr.amady.tp.model;

import java.util.Date;

public class Commande {
    public int id;
    public int id_client;
    public int id_table;
    public double total;
    public Date date_commande;

    public Commande() {}

    public Commande(int id, int ic, int it, double t, Date d) {
        this.id = id;
        this.id_client = ic;
        this.id_table = it;
        this.total = t;
        this.date_commande = d;
    }

    public int getIdClient() { return id_client; }
    public int getIdTable() { return id_table; }
    public double getTotal() { return total; }
}