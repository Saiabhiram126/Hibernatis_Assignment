package com.vivek.repository;

import com.vivek.entity.*;
import com.vivek.config.JPAUtil;
import jakarta.persistence.*;
import java.util.*;

public class TicketRepository {

    public void save(Ticket ticket) {
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(ticket);
        em.getTransaction().commit();

        em.close();
    }

    public List<Ticket> findByMovie(String movieName) {
        EntityManager em = JPAUtil.getEntityManager();

        List<Ticket> tickets = em.createQuery(
            "SELECT t FROM Ticket t WHERE t.theater IN " +
            "(SELECT th FROM Movie m JOIN m.theaters th WHERE m.name = :name)",
            Ticket.class)
            .setParameter("name", movieName)
            .getResultList();

        em.close();
        return tickets;
    }
}