package cws;

public class TestDB {
    public static void main(String[] args) {
        if (DatabaseConnection.getDBConnection() != null) {
            System.out.println("✅ Connected to MySQL successfully!");
        } else {
            System.out.println("❌ Connection failed.");
        }
    }
}
