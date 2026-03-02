package com.novus.digitalwallet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String walletAddress;

    private BigDecimal balance;

    public Wallet() {

    }
    public Wallet(String walletAddress, BigDecimal balance) {
        this.walletAddress = walletAddress;
        this.balance = balance;
    }
}



