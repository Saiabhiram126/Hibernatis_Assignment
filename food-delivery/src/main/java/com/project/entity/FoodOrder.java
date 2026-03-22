package com.vivek.entity;

import jakarta.persistence.*;

@Entity
public class FoodOrder {

    @Id
    @GeneratedValue
    private int id;

    private double price;

    private String itemName;

    @ManyToOne
    private User user;

    @ManyToOne
    private Restaurant restaurant;

    public int getId() { return id; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public String getItemName() { return itemName; }

    public void setItemName(String itemName) { this.itemName = itemName; }

    public void setUser(User user) { this.user = user; }

    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
}