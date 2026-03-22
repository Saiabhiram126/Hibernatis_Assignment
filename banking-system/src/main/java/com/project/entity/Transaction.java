package com.vivek.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue
    private int id;

    private String type; // DEPOSIT / WITHDRAW

    private double amount;

    @ManyToOne
    private Account account;

    public void setType(String type) { this.type = type; }

    public void setAmount(double amount) { this.amount = amount; }

    public void setAccount(Account account) { this.account = account; }
}