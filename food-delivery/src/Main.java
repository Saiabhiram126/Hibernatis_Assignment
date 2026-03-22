package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;

public class Main {

    public static void main(String[] args) {

        FoodService service = new FoodService();

        User user = new User();
        user.setName("Vivek");

        Restaurant restaurant = new Restaurant();
        restaurant.setName("Dominos");

        FoodOrder order1 = new FoodOrder();
        order1.setItemName("Pizza");
        order1.setPrice(300);
        order1.setUser(user);
        order1.setRestaurant(restaurant);

        service.placeOrder(order1);

        System.out.println("Orders:");
        service.trackUserOrders(user.getId());

        System.out.println("Total Bill: " + service.calculateTotalBill(user.getId()));
    }
}