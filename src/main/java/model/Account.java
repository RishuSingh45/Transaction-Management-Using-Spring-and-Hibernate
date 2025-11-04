package com.example.bank.model; // <-- 1. This package must match your folder structure

// 2. You MUST import all the annotations you use
import jakarta.persistence.*;
import java.math.BigDecimal;

// 3. The annotations go directly on the class
@Entity
@Table(name = "accounts")
public class Account { // <-- 4. This is the ONLY class declaration

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_name")
    private String ownerName;

    @Column(name = "balance", precision = 19, scale = 4)
    private BigDecimal balance;

    // Required no-arg constructor
    public Account() {}

    public Account(String ownerName, BigDecimal balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        // Use %.2f to format balance as currency
        return String.format("Account{id=%d, ownerName='%s', balance=$%.2f}",
                id, ownerName, balance);
    }
}
// 5. Removed the extra closing "}" from the outer class

