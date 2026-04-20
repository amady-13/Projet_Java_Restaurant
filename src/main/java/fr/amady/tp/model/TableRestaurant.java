package fr.amady.tp.model;

public class TableRestaurant {
    private int id;
    private String statut;

    public TableRestaurant() {}
    public TableRestaurant(int id, String statut) {
        this.id = id;
        this.statut = statut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "Table N° " + id + " (" + statut + ")";
    }
}