package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Hanterar anslutningen till databasen och testar att den fungerar.
 */
public class JDBC {

    private static final String URL = "jdbc:mysql://localhost:3308/vetclinic";
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {
            System.out.println("Anslutningen till databasen fungerar!");

        } catch (SQLException e) {
            System.out.println("Kunde inte ansluta till databasen.");
            e.printStackTrace();
        }
    }
}
