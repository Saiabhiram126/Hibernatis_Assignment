package com.vivek.repository;

import com.vivek.entity.Account;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class AccountRepository {

    public void save(Account acc) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(acc);
        em.getTransaction().commit();

        em.close();
    }
}