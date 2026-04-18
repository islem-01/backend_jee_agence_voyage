package com.agence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Hotel.
 * Relation OneToMany avec Chambre (Ch.3 — mapping bidirectionnel)
 */
@Entity
@Table(name = "hotels")
public class Hotel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_hotel")
    private int idHotel;

    @Column(name = "nom_hotel", nullable = false, length = 150)
    private String nomHotel;

    @Column(length = 100)
    private String ville;

    @Column(length = 200)
    private String adresse;

    private int categorie;          // nombre d'étoiles (1-5)

    @Column(columnDefinition = "TEXT")
    private String description;

    // OneToMany bidirectionnel — un hôtel a plusieurs chambres
    @OneToMany(mappedBy = "hotel",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private List<Chambre> chambres = new ArrayList<>();

    // ── constructeurs ──────────────────────────────────────────────────
    public Hotel() {
    }

    public Hotel(String nomHotel, String ville, String adresse,
                 int categorie, String description) {
        this.nomHotel = nomHotel;
        this.ville = ville;
        this.adresse = adresse;
        this.categorie = categorie;
        this.description = description;
    }

    // ── getters / setters ──────────────────────────────────────────────
    public int getIdHotel() {
        return idHotel;
    }

    public void setIdHotel(int id) {
        this.idHotel = id;
    }

    public String getNomHotel() {
        return nomHotel;
    }

    public void setNomHotel(String n) {
        this.nomHotel = n;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String v) {
        this.ville = v;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String a) {
        this.adresse = a;
    }

    public int getCategorie() {
        return categorie;
    }

    public void setCategorie(int c) {
        this.categorie = c;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String d) {
        this.description = d;
    }

    public List<Chambre> getChambres() {
        return chambres;
    }

    public void setChambres(List<Chambre> c) {
        this.chambres = c;
    }
}
