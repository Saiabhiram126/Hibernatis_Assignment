package com.vivek.repository;

import com.vivek.entity.Customer;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class CustomerRepository {

    public void save(Customer customer) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(customer);
        em.getTransaction().commit();

        em.close();
    }
}