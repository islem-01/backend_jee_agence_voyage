package com.agence.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Utilitaire JPA : fournit l'EntityManagerFactory en singleton.
 * Chapitre 3 : @PersistenceUnit / EntityManagerFactory
 */
public class JPAUtil {

    private static EntityManagerFactory emf;

    static {
        // "agencePU" = nom de la persistence-unit dans persistence.xml
        emf = Persistence.createEntityManagerFactory("agencePU");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
