package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Restaurant {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    private List<FoodOrder> orders = new ArrayList<>();

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<FoodOrder> getOrders() { return orders; }
}