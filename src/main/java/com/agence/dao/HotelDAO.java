package com.agence.dao;

import com.agence.entities.Hotel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class HotelDAO {

    // ── CREATE ──────────────────────────────────────────────────────────
    public Hotel ajouter(Hotel hotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(hotel);
            tx.commit();
            return hotel;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // ── READ — un seul hôtel ────────────────────────────────────────────
    public Hotel trouverParId(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Chapitre 3 : Object find(Class cl, Object key)
            return em.find(Hotel.class, id);
        } finally {
            em.close();
        }
    }

    // ── READ — tous les hôtels ──────────────────────────────────────────
    public List<Hotel> listerTous() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Chapitre 3 : createQuery JPQL
            return em.createQuery("SELECT h FROM Hotel h", Hotel.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // ── READ — recherche par ville ──────────────────────────────────────
    public List<Hotel> rechercherParVille(String ville) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT h FROM Hotel h WHERE LOWER(h.ville) LIKE :ville",
                            Hotel.class)
                    .setParameter("ville", "%" + ville.toLowerCase() + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // ── READ — recherche par ville + catégorie ──────────────────────────
    public List<Hotel> rechercher(String ville, int categorie) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT h FROM Hotel h WHERE 1=1";
            if (ville != null && !ville.isEmpty())
                jpql += " AND LOWER(h.ville) LIKE :ville";
            if (categorie > 0)
                jpql += " AND h.categorie = :categorie";

            var q = em.createQuery(jpql, Hotel.class);
            if (ville != null && !ville.isEmpty())
                q.setParameter("ville", "%" + ville.toLowerCase() + "%");
            if (categorie > 0)
                q.setParameter("categorie", categorie);

            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // ── UPDATE ──────────────────────────────────────────────────────────
    public Hotel modifier(Hotel hotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Hotel h = em.merge(hotel);   // merge = UPDATE si l'entité existe
            tx.commit();
            return h;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // ── DELETE ──────────────────────────────────────────────────────────
    public void supprimer(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Hotel h = em.find(Hotel.class, id);
            if (h != null) em.remove(h);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}


