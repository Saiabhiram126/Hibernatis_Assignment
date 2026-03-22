package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class DoctorRepository {

    public void save(Doctor d) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(d);
        em.getTransaction().commit();
        em.close();
    }

    public Doctor find(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Doctor d = em.find(Doctor.class, id);
        em.close();
        return d;
    }
}