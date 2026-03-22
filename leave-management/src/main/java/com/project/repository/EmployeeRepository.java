package com.vivek.repository;

import com.vivek.entity.Employee;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;

public class EmployeeRepository {

    public void save(Employee e) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
        em.close();
    }

    public Employee findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Employee e = em.find(Employee.class, id);
        em.close();
        return e;
    }
}