package com.vivek.repository;

import com.vivek.entity.Transaction;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class TransactionRepository {

    public void save(Transaction t) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(t);
        em.getTransaction().commit();

        em.close();
    }
}