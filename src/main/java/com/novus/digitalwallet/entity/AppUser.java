package com.novus.digitalwallet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// TODO: Mark this class as a JPA Entity
@Entity
// TODO: Map this entity to a table named "app_users"
@Table(name = "app_users")
@Getter
@Setter
public class AppUser {

    // TODO: Define the Primary Key
    @Id
    // TODO: Set the generation strategy to IDENTITY (Auto-Increment)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;

    // RELATIONSHIP MAPPING SECTION:

    // TODO: Define the relationship: One User has exactly One Wallet
    // Challenge 1: Configure 'cascade' to ALL operations.
    //              (If we delete the User, the Wallet must be destroyed automatically)
    @OneToOne(cascade = CascadeType.ALL)
    // Challenge 2: Create the Foreign Key column.
    //              - Name the column "wallet_id" inside the app_users table.
    //              - Point it to the "id" column of the Wallet table.
    @JoinColumn(name = "wallet_id", referencedColumnName = "id")
    private Wallet wallet;

    // CONSTRUCTORS:
    // No-args constructor is required by JPA
    public AppUser() {

    }

    public AppUser(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // TODO: Write the Getters and Setters for all fields
    // You have 2 options:
    // 1. Manually write them
    // 2. Use Lombok annotations to generate them automatically using @Getter and @Setter
}