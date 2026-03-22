package com.vivek.repository;

import com.vivek.entity.Student;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class StudentRepository {

    public void save(Student student) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(student);
        em.getTransaction().commit();

        em.close();
    }
}