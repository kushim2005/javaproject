package cws;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    
    public static Connection getDBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Make sure 'hospital' database exists in MySQL Workbench
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", 
                "root", 
                "Kushi@2013"
            );

            return conn;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "❌ Error connecting to the database:\n" + e.getMessage());
            return null;
        }
    }
}

