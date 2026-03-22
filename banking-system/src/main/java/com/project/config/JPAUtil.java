package com.vivek.config;

import jakarta.persistence.*;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bankPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}