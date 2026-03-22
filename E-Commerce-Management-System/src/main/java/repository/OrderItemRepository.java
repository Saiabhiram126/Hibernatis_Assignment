package com.vivek.repository;

import com.vivek.entity.OrderItem;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class OrderItemRepository {

    public void save(OrderItem item) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(item);
        em.getTransaction().commit();

        em.close();
    }
}