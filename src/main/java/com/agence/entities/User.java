// ═══════════════════════════════════════════════════════════════════════
// COUCHE ENTITÉS JPA  —  com/agence/entities/
// Basé sur Chapitre 3 : @Entity, @Table, @Id, @GeneratedValue,
//                        @OneToMany, @ManyToOne, @ManyToMany, @Inheritance
// Correspond au diagramme de classes fourni
// ═══════════════════════════════════════════════════════════════════════

// ─── fichier : User.java ────────────────────────────────────────────────
package com.agence.entities;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entité User — superclasse de Client.
 * Chapitre 3 : @Entity, @Table, @Id, @GeneratedValue, @Inheritance
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)   // CLIENT hérite de USER
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private int idUser;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "mot_passe", nullable = false)
    private String motPasse;

    @Column(length = 200)
    private String adresse;

    @Column(length = 20)
    private String phone;

    // rôle : "ADMIN" | "CLIENT" | "AGENCE"
    @Column(length = 20)
    private String role;

    // ── constructeurs ──────────────────────────────────────────────────
    public User() {}

    public User(String nom, String prenom, String email,
                String motPasse, String adresse, String phone, String role) {
        this.nom = nom; this.prenom = prenom; this.email = email;
        this.motPasse = motPasse; this.adresse = adresse;
        this.phone = phone; this.role = role;
    }

    // ── getters / setters ──────────────────────────────────────────────
    public int getIdUser()            { return idUser; }
    public void setIdUser(int id)     { this.idUser = id; }
    public String getNom()            { return nom; }
    public void setNom(String nom)    { this.nom = nom; }
    public String getPrenom()         { return prenom; }
    public void setPrenom(String p)   { this.prenom = p; }
    public String getEmail()          { return email; }
    public void setEmail(String e)    { this.email = e; }
    public String getMotPasse()       { return motPasse; }
    public void setMotPasse(String p) { this.motPasse = p; }
    public String getAdresse()        { return adresse; }
    public void setAdresse(String a)  { this.adresse = a; }
    public String getPhone()          { return phone; }
    public void setPhone(String ph)   { this.phone = ph; }
    public String getRole()           { return role; }
    public void setRole(String r)     { this.role = r; }
}



