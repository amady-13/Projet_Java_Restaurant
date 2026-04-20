package fr.amady.tp.dao;

import fr.amady.tp.database.DatabaseConnection;
import fr.amady.tp.model.Produit;
import java.sql.*;
import java.util.List;

public class CommandeDAO {
    public void enregistrerCommande(double total, List<Produit> produits, int idTable) {
        String sqlCommande = "INSERT INTO commande (total, id_table, id_client) VALUES (?, ?, 1)";
        String sqlLigne = "INSERT INTO ligne_commande (id_commande, id_produit, quantite, sous_total) VALUES (?, ?, ?, ?)";
        String sqlUpdateTable = "UPDATE table_restaurant SET statut = 'Occupée' WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            PreparedStatement pstmtC = conn.prepareStatement(sqlCommande, Statement.RETURN_GENERATED_KEYS);
            pstmtC.setDouble(1, total);
            pstmtC.setInt(2, idTable);
            pstmtC.executeUpdate();

            ResultSet rs = pstmtC.getGeneratedKeys();
            if (rs.next()) {
                int commandeId = rs.getInt(1);
                PreparedStatement pstmtL = conn.prepareStatement(sqlLigne);
                for (Produit p : produits) {
                    pstmtL.setInt(1, commandeId);
                    pstmtL.setInt(2, p.getId());
                    pstmtL.setInt(3, 1);
                    pstmtL.setDouble(4, p.getPrix());
                    pstmtL.executeUpdate();
                }

                PreparedStatement pstmtT = conn.prepareStatement(sqlUpdateTable);
                pstmtT.setInt(1, idTable);
                pstmtT.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}