package com.novus.digitalwallet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// TODO: Mark this class as a JPA Entity
@Entity
@Getter
@Setter
public class Wallet {

    // TODO: Define the Primary Key 'id'
    @Id
    // TODO: Configure it to Auto-Increment (IDENTITY strategy)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: Add a specific Column Constraint
    // Challenge: Ensuring no two wallets have the same address is crucial.
    //            1. Make this column "unique"
    //            2. Make this column "not null"
    @Column(nullable = false, unique = true)
    private String walletAddress;

    // Using BigDecimal is best practice for money
    private BigDecimal balance;

    // CONSTRUCTORS:

    // Default Constructor (Unparameterized Constructor required by JPA)
    public Wallet() {

    }

    // TODO: Write the parameterized Constructor (to set walletAddress and balance)
    public Wallet(String walletAddress, BigDecimal balance) {
        this.walletAddress = walletAddress;
        this.balance = balance;
    }

    // TODO: Write the Getters and Setters for all fields
    // You have 2 options:
    // 1. Manually write them
    // 2. Use Lombok annotations to generate them automatically using @Getter and @Setter
}



