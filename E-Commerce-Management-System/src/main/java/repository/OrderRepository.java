package com.vivek.repository;

import com.vivek.entity.Order;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class OrderRepository {

    public void save(Order order) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();

        em.close();
    }
}