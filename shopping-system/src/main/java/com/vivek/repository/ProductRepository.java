package com.vivek.repository;

import com.vivek.entity.Product;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class ProductRepository {

    public void save(Product product) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(product);
        em.getTransaction().commit();

        em.close();
    }
}