package com.vivek.repository;

import com.vivek.entity.Movie;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class MovieRepository {

    public void save(Movie movie) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(movie);
        em.getTransaction().commit();

        em.close();
    }
}