package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Customer {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @OneToMany(mappedBy = "customer")
    private List<Account> accounts = new ArrayList<>();

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<Account> getAccounts() { return accounts; }
}