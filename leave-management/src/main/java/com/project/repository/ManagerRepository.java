package com.vivek.repository;

import com.vivek.entity.Manager;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class ManagerRepository {

    public void save(Manager m) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(m);
        em.getTransaction().commit();
        em.close();
    }

    public Manager findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Manager m = em.find(Manager.class, id);
        em.close();
        return m;
    }
}