package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        EcommerceService service = new EcommerceService();

        User user = new User();
        user.setName("Vivek");

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(70000);

        Product p2 = new Product();
        p2.setName("Phone");
        p2.setPrice(20000);

        service.addUser(user);
        service.addProduct(p1);
        service.addProduct(p2);

        service.placeOrder(user, Arrays.asList(p1, p2));

        System.out.println("🛒 Order placed successfully!");
    }
}