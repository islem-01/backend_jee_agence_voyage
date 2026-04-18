package com.agence.dao;


import com.agence.entities.Avis;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class AvisDAO {

    public Avis ajouter(Avis avis) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin(); em.persist(avis); tx.commit(); return avis;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }

    public List<Avis> listerParHotel(int hotelId) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT a FROM Avis a WHERE a.hotel.idHotel = :hid",
                            Avis.class)
                    .setParameter("hid", hotelId)
                    .getResultList();
        } finally { em.close(); }
    }

    public double moyenneNotes(int hotelId) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        try {
            Double moy = em.createQuery(
                            "SELECT AVG(n.valeur) FROM Note n " +
                                    "WHERE n.hotel.idHotel = :hid", Double.class)
                    .setParameter("hid", hotelId)
                    .getSingleResult();
            return moy == null ? 0.0 : moy;
        } finally { em.close(); }
    }
}

