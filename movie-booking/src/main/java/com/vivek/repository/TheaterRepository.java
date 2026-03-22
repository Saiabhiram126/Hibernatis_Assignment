package com.vivek.repository;

import com.vivek.entity.Theater;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class TheaterRepository {

    public void save(Theater theater) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(theater);
        em.getTransaction().commit();

        em.close();
    }
}