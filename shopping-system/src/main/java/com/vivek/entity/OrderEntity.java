package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class OrderEntity {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    private Customer customer;

    @ManyToMany
    private List<Product> products = new ArrayList<>();

    public int getId() { return id; }

    public Customer getCustomer() { return customer; }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }
}