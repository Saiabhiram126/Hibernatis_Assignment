package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        ShoppingService service = new ShoppingService();

        Customer customer = new Customer();
        customer.setName("Vivek");

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(50000);

        Product p2 = new Product();
        p2.setName("Mouse");
        p2.setPrice(500);

        service.addCustomer(customer);
        service.addProduct(p1);
        service.addProduct(p2);

        service.placeOrder(customer, Arrays.asList(p1, p2));

        System.out.println("✅ Order placed successfully!");
    }
}