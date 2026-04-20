package fr.amady.tp.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {
        Connection cn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_restaurant", "root", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cn;
    }
}