package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class EcommerceService {

    private UserRepository userRepo = new UserRepository();
    private ProductRepository productRepo = new ProductRepository();
    private OrderRepository orderRepo = new OrderRepository();

    public void addUser(User u) {
        userRepo.save(u);
    }

    public void addProduct(Product p) {
        productRepo.save(p);
    }

    public void placeOrder(User u, List<Product> products) {

        Order order = new Order();
        order.setUser(u);

        for (Product p : products) {
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(p);
            item.setQuantity(1);

            order.getItems().add(item);
        }

        orderRepo.save(order);
    }

    public void viewOrders(User u) {
        u.getOrders().forEach(order ->
            System.out.println("Order ID: " + order.getId())
        );
    }
}