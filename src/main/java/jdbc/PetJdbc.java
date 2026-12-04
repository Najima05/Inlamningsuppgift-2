package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Tillhandahåller JDBC-baserade operationer för att hämta djurposter från databasen.
 * Klassen innehåller hjälpmetoder som söker i tabellen pet och skriver ut
 * information om matchande djur till konsolen. Databasanslutningar hämtas via
 * den konfigurerade JDBC-anslutningsleverantören, och SQL-fel hanteras i
 * metoderna genom att skriva ut ett felmeddelande och en stackspårning.
 */
public class PetJdbc {

    public static void listAllPets() {

        String sql = "select * from pet";

        try (Connection connection = JDBC.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int petId = resultSet.getInt("pet_id");
                String name = resultSet.getString("name");
                String species = resultSet.getString("species");
                int ownerId = resultSet.getInt("owner_id");

                System.out.println("Pet ID: " + petId);
                System.out.println("Name: " + name);
                System.out.println("Species: " + species);
                System.out.println("Owner ID: " + ownerId);
                System.out.println("--------------------");
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve pets.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        findPetsByName("Rex");

    }

    public static void findPetsByName(String name) {

        String sql = "select * from pet where name = ?";

        try (Connection connection = JDBC.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    System.out.println("Name: " + resultSet.getString("name"));
                    System.out.println("Species: " + resultSet.getString("species"));
                    System.out.println("--------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not find pet.");
            e.printStackTrace();
        }
    }
}
