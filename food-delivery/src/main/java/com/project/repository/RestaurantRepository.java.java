package com.vivek.repository;

import com.vivek.entity.Restaurant;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class RestaurantRepository {

    public void save(Restaurant r) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(r);
        em.getTransaction().commit();

        em.close();
    }

    public Restaurant find(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Restaurant r = em.find(Restaurant.class, id);
        em.close();
        return r;
    }
}