
// ─── fichier : UserDAO.java ─────────────────────────────────────────────
package com.agence.dao;

import com.agence.entities.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class UserDAO {

    public User ajouter(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin(); em.persist(user); tx.commit(); return user;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }

    /** Authentification : email + mot de passe */
    public User authentifier(String email, String motPasse) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<User> result = em.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email " +
                    "AND u.motPasse = :mp", User.class)
                    .setParameter("email", email)
                    .setParameter("mp", motPasse)
                    .getResultList();
            return result.isEmpty() ? null : result.get(0);
        } finally { em.close(); }
    }

    public User trouverParId(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return em.find(User.class, id); }
        finally { em.close(); }
    }

    public List<User> listerTous() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u", User.class)
                     .getResultList();
        } finally { em.close(); }
    }

    public User modifier(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin(); User u = em.merge(user); tx.commit(); return u;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }

    public void supprimer(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            User u = em.find(User.class, id);
            if (u != null) em.remove(u);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); throw e;
        } finally { em.close(); }
    }
}


