package Database;

import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/fitnessdb";
    private static final String USER = "postgres";
    private static final String PASS = "1212";

    public static java.sql.Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("DB not connect: " + e.getMessage());
        }
    }
}