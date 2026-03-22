package com.vivek.repository;

import com.vivek.entity.Faculty;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class FacultyRepository {

    public void save(Faculty faculty) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(faculty);
        em.getTransaction().commit();

        em.close();
    }
}