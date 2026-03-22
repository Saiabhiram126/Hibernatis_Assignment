package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class AppointmentRepository {

    public void save(Appointment a) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(a);
        em.getTransaction().commit();
        em.close();
    }

    public List<Appointment> findByDoctor(int doctorId) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Appointment> list = em.createQuery(
                "FROM Appointment a WHERE a.doctor.id = :id", Appointment.class)
                .setParameter("id", doctorId)
                .getResultList();
        em.close();
        return list;
    }
}