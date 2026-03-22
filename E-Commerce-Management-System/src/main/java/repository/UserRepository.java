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
}