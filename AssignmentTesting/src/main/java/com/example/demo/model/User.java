package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

// The @Entity annotation is implied by the use of JpaRepository<User, Long>[cite: 31].
@Entity
public class User {

    @Id // The primary key for the entity.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configures the way the ID is generated.
    private Long id;

    private String name;

    /**
     * A no-argument constructor is required by the JPA specification.
     */
    public User() {
    }

    /**
     * This constructor is used in the provided test examples.
     * @param id The user's unique identifier.
     * @param name The user's name.
     */
    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Standard getter for the id field.
    public Long getId() {
        return id;
    }

    // Standard setter for the id field.
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Standard getter for the name field. This method is directly referenced in the
     * UserService class[cite: 27].
     */
    public String getName() {
        return name;
    }

    // Standard setter for the name field.
    public void setName(String name) {
        this.name = name;
    }
}