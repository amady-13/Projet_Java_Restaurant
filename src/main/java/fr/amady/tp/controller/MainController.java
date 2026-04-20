package fr.amady.tp.controller;

import fr.amady.tp.dao.*;
import fr.amady.tp.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {
    @FXML private ListView<Produit> listeProduits;
    @FXML private TableView<Produit> tablePanier;
    @FXML private TableColumn<Produit, String> colProduit;
    @FXML private TableColumn<Produit, Double> colPrix;

    @FXML private ComboBox<TableRestaurant> comboTables;
    @FXML private ComboBox<String> comboClients;

    @FXML private TableView<TableRestaurant> tableGestionTables;
    @FXML private TableColumn<TableRestaurant, Integer> colIdTable;
    @FXML private TableColumn<TableRestaurant, String> colStatutTable;

    private final ProduitDAO pdao = new ProduitDAO();
    private final CommandeDAO cdao = new CommandeDAO();
    private final TableDAO tdao = new TableDAO();
    private final ObservableList<Produit> panier = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (colProduit != null) colProduit.setCellValueFactory(new PropertyValueFactory<>("nom"));
        if (colPrix != null) colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        if (tablePanier != null) tablePanier.setItems(panier);

        if (colIdTable != null) colIdTable.setCellValueFactory(new PropertyValueFactory<>("id"));
        if (colStatutTable != null) colStatutTable.setCellValueFactory(new PropertyValueFactory<>("statut"));

        if (listeProduits != null) {
            listeProduits.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2) {
                    Produit selection = listeProduits.getSelectionModel().getSelectedItem();
                    if (selection != null) panier.add(selection);
                }
            });
        }
        actualiserTout();
    }

    private void actualiserTout() {
        if (listeProduits != null) listeProduits.setItems(pdao.getTousLesProduits());
        if (comboTables != null) comboTables.setItems(FXCollections.observableArrayList(tdao.getTablesLibres()));
        if (comboClients != null) comboClients.setItems(FXCollections.observableArrayList("Amady", "Teddy", "Aïda"));
        if (tableGestionTables != null) tableGestionTables.setItems(FXCollections.observableArrayList(tdao.getToutesLesTables()));
    }

    @FXML
    public void handlePasserCommande() {
        TableRestaurant t = comboTables.getSelectionModel().getSelectedItem();
        if (t == null || panier.isEmpty()) return;

        double total = panier.stream().mapToDouble(Produit::getPrix).sum();
        cdao.enregistrerCommande(total, panier, t.getId());
        tdao.modifierStatut(t.getId(), "Occupée");

        panier.clear();
        actualiserTout();
    }

    @FXML
    public void handleLibererTable() {
        TableRestaurant selection = tableGestionTables.getSelectionModel().getSelectedItem();
        if (selection != null) {
            tdao.modifierStatut(selection.getId(), "Libre");
            actualiserTout();
        }
    }
}