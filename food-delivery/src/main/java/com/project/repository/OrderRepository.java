package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class OrderRepository {

    public void save(FoodOrder order) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();

        em.close();
    }

    public List<FoodOrder> findByRestaurant(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        List<FoodOrder> list = em.createQuery(
                "FROM FoodOrder o WHERE o.restaurant.id = :id",
                FoodOrder.class)
                .setParameter("id", id)
                .getResultList();

        em.close();
        return list;
    }

    public List<FoodOrder> findByUser(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        List<FoodOrder> list = em.createQuery(
                "FROM FoodOrder o WHERE o.user.id = :id",
                FoodOrder.class)
                .setParameter("id", id)
                .getResultList();

        em.close();
        return list;
    }
}