package fr.amady.tp.dao;

import fr.amady.tp.database.DatabaseConnection;
import fr.amady.tp.model.Produit;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class ProduitDAO {
    public ObservableList<Produit> getTousLesProduits() {
        ObservableList<Produit> produits = FXCollections.observableArrayList();
        String sql = "SELECT * FROM produit";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Produit p = new Produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setCategorie(rs.getString("categorie"));
                produits.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return produits;
    }

    public void ajouterProduit(Produit p) {
        String sql = "INSERT INTO produit (nom, prix, categorie) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getNom());
            pstmt.setDouble(2, p.getPrix());
            pstmt.setString(3, p.getCategorie());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}