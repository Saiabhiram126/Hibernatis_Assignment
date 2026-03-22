package com.vivek.repository;

import com.vivek.entity.User;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class UserRepository {

    public void save(User user) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();

        em.close();
    }

    public User find(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        User user = em.find(User.class, id);
        em.close();
        return user;
    }
}