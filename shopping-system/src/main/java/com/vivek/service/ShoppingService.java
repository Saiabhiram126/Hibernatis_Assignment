package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class ShoppingService {

    private CustomerRepository customerRepo = new CustomerRepository();
    private ProductRepository productRepo = new ProductRepository();
    private OrderRepository orderRepo = new OrderRepository();

    public void addCustomer(Customer c) {
        customerRepo.save(c);
    }

    public void addProduct(Product p) {
        productRepo.save(p);
    }

    public void placeOrder(Customer c, List<Product> products) {
        OrderEntity order = new OrderEntity();
        order.setCustomer(c);
        order.getProducts().addAll(products);

        orderRepo.save(order);
    }

    public double calculateTotal(OrderEntity order) {
        return order.getProducts()
                .stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void getOrderHistory(int customerId) {
        List<OrderEntity> orders = orderRepo.findByCustomer(customerId);

        orders.forEach(o -> System.out.println("Order ID: " + o.getId()));
    }
}