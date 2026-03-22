package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class FoodService {

    private OrderRepository orderRepo = new OrderRepository();

    public void placeOrder(FoodOrder order) {
        orderRepo.save(order);
    }

    public void trackUserOrders(int userId) {
        orderRepo.findByUser(userId)
                .forEach(o -> System.out.println(o.getItemName() + " - " + o.getPrice()));
    }

    public void getOrdersByRestaurant(int restaurantId) {
        orderRepo.findByRestaurant(restaurantId)
                .forEach(o -> System.out.println(o.getItemName()));
    }

    public double calculateTotalBill(int userId) {
        return orderRepo.findByUser(userId)
                .stream()
                .mapToDouble(FoodOrder::getPrice)
                .sum();
    }
}