package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class OrderRepository {

    public void save(OrderEntity order) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();

        em.close();
    }

    public List<OrderEntity> findByCustomer(int customerId) {
        EntityManager em = JPAUtil.getEntityManager();

        List<OrderEntity> orders = em.createQuery(
                "SELECT o FROM OrderEntity o WHERE o.customer.id = :id",
                OrderEntity.class)
                .setParameter("id", customerId)
                .getResultList();

        em.close();
        return orders;
    }
}