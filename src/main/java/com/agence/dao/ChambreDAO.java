package com.agence.dao;


import com.agence.entities.Chambre;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.Date;
import java.util.List;

public class ChambreDAO {

    public Chambre ajouter(Chambre chambre) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(chambre);
            tx.commit();
            return chambre;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }

    public Chambre trouverParId(int id) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        try { return em.find(Chambre.class, id); }
        finally { em.close(); }
    }

    public List<Chambre> listerParHotel(int hotelId) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT c FROM Chambre c WHERE c.hotel.idHotel = :hid",
                            Chambre.class)
                    .setParameter("hid", hotelId)
                    .getResultList();
        } finally { em.close(); }
    }

    /**
     * Chambres disponibles entre deux dates (aucune réservation CONFIRMEE
     * ou EN_ATTENTE ne chevauche la période demandée)
     */
    public List<Chambre> listerDisponibles(int hotelId,
                                           Date dateArrivee,
                                           Date dateDepart) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        try {
            String jpql =
                    "SELECT c FROM Chambre c " +
                            "WHERE c.hotel.idHotel = :hid " +
                            "  AND c.disponibilite = true " +
                            "  AND c.idChambre NOT IN (" +
                            "    SELECT r.chambre.idChambre FROM Reservation r " +
                            "    WHERE r.statut IN ('EN_ATTENTE','CONFIRMEE') " +
                            "      AND r.dateArrivee < :dep " +
                            "      AND r.dateDepart  > :arr" +
                            "  )";
            return em.createQuery(jpql, Chambre.class)
                    .setParameter("hid", hotelId)
                    .setParameter("arr", dateArrivee)
                    .setParameter("dep", dateDepart)
                    .getResultList();
        } finally { em.close(); }
    }

    public Chambre modifier(Chambre chambre) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Chambre c = em.merge(chambre);
            tx.commit(); return c;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }

    public void supprimer(int id) {
        EntityManager em = com.agence.dao.JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Chambre c = em.find(Chambre.class, id);
            if (c != null) em.remove(c);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }
}

