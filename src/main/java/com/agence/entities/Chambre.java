package com.agence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité Chambre.
 * ManyToOne vers Hotel (Ch.3 — côté fils de la relation)
 * OneToMany vers Promotion
 */
@Entity
@Table(name = "chambres")
public class Chambre implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_chambre")
    private int idChambre;

    @Column(length = 50)
    private String type;            // "Simple" | "Double" | "Suite"

    private int capacite;

    @Column(name = "prix_par_nuit")
    private double prixParNuit;

    private boolean disponibilite;

    // ManyToOne : plusieurs chambres → un seul hôtel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hotel", nullable = false)
    private Hotel hotel;

    @OneToMany(mappedBy = "chambre",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Promotion> promotions = new ArrayList<>();

    // ── constructeurs ──────────────────────────────────────────────────
    public Chambre() {
    }

    public Chambre(String type, int capacite, double prixParNuit,
                   boolean disponibilite, Hotel hotel) {
        this.type = type;
        this.capacite = capacite;
        this.prixParNuit = prixParNuit;
        this.disponibilite = disponibilite;
        this.hotel = hotel;
    }

    // ── getters / setters ──────────────────────────────────────────────
    public int getIdChambre() {
        return idChambre;
    }

    public void setIdChambre(int id) {
        this.idChambre = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String t) {
        this.type = t;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int c) {
        this.capacite = c;
    }

    public double getPrixParNuit() {
        return prixParNuit;
    }

    public void setPrixParNuit(double p) {
        this.prixParNuit = p;
    }

    public boolean isDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(boolean d) {
        this.disponibilite = d;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel h) {
        this.hotel = h;
    }

    public List<Promotion> getPromotions() {
        return promotions;
    }

    public void setPromotions(List<Promotion> p) {
        this.promotions = p;
    }
}
