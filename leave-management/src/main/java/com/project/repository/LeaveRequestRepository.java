package com.vivek.repository;

import com.vivek.entity.LeaveRequest;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class LeaveRequestRepository {

    public void save(LeaveRequest lr) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(lr);
        em.getTransaction().commit();
        em.close();
    }

    public LeaveRequest findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        LeaveRequest lr = em.find(LeaveRequest.class, id);
        em.close();
        return lr;
    }

    public List<LeaveRequest> findByEmployee(int empId) {
        EntityManager em = JPAUtil.getEntityManager();

        List<LeaveRequest> list = em.createQuery(
                "FROM LeaveRequest l WHERE l.employee.id = :id",
                LeaveRequest.class)
                .setParameter("id", empId)
                .getResultList();

        em.close();
        return list;
    }
}