package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    public int getId() { return id; }

    public void setUser(User user) { this.user = user; }

    public List<OrderItem> getItems() { return items; }
}