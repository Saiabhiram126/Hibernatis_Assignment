package com.vivek.repository;

import com.vivek.entity.Course;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class CourseRepository {

    public void save(Course course) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(course);
        em.getTransaction().commit();

        em.close();
    }

    public List<Course> findAll() {
        EntityManager em = JPAUtil.getEntityManager();

        List<Course> courses = em.createQuery("FROM Course", Course.class).getResultList();

        em.close();
        return courses;
    }
}