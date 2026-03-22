package com.vivek.entity;

import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;

    private int quantity;

    public void setOrder(Order order) { this.order = order; }

    public void setProduct(Product product) { this.product = product; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
}