package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class PatientRepository {

    public void save(Patient p) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public Patient find(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Patient p = em.find(Patient.class, id);
        em.close();
        return p;
    }
}