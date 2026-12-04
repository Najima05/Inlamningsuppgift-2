package jpa;

import jakarta.persistence.*;

/**
 * Representerar en husdjursentitet som lagras i databastabellen pet.
 * Entiteten modellerar en husdjurspost kopplad till en ägare och är avsedd att användas
 * med Jakarta Persistence för databasfrågor och hantering av entiteter.
 */
@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private int petId;

    @Column(name = "name")
    private String name;

    @Column(name = "species")
    private String species;

    @Column(name = "owner_id")
    private int ownerId;

    public Pet() {
    }

    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getOwnerId() {
        return ownerId;
    }

    @Override
    public String toString() {
        return "Pet{" +
                "petId=" + petId +
                ", name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", ownerId=" + ownerId +
                '}';
    }
}