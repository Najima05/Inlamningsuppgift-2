package jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Tillhandahåller en ingångspunkt baserad på Jakarta Persistence för att hämta
 * djurposter från veterinärklinikens persistensenhet.
 * Klassen skapar en entitetshanterare med den konfigurerade persistensenheten,
 * läser databasens inloggningsuppgifter från miljövariabler, hämtar alla sparade
 * {@link Pet}-entiteter och skriver ut varje hämtat djur till standardutmatningen.
 * Persistensresurserna stängs när frågan har slutförts.
 */
public class PetJpa {

    public static void listAllPets() {

        Map<String, Object> properties = new HashMap<>();

        properties.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        properties.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASSWORD"));

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("vetclinic-unit", properties);


        EntityManager entityManager = factory.createEntityManager();

        try {
            List<Pet> pets = entityManager
                    .createQuery("select p from Pet p", Pet.class)
                    .getResultList();

            for (Pet pet : pets) {
                System.out.println(pet);
            }

        } finally {
            entityManager.close();
            factory.close();
        }
    }

    public static void main(String[] args) {
        listAllPets();
    }
}
