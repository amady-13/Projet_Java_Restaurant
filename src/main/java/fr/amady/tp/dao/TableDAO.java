package fr.amady.tp.dao;

import fr.amady.tp.database.DatabaseConnection;
import fr.amady.tp.model.TableRestaurant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TableDAO {

    // On change cette méthode pour qu'elle récupère TOUT
    public List<TableRestaurant> getTablesLibres() {
        List<TableRestaurant> liste = new ArrayList<>();
        String sql = "SELECT id, statut FROM table_restaurant"; // Plus de WHERE statut='Libre'
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new TableRestaurant(rs.getInt("id"), rs.getString("statut")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    public List<TableRestaurant> getToutesLesTables() {
        return getTablesLibres(); // Utilise la même logique
    }

    public void modifierStatut(int id, String statut) {
        String sql = "UPDATE table_restaurant SET statut = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, statut);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}