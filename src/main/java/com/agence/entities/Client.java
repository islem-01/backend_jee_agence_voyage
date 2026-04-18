package com.agence.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Client hérite de User.
 * Relation OneToMany avec Reservation (Ch.3 — mapping bidirectionnel)
 */
@Entity
@Table(name = "clients")
@PrimaryKeyJoinColumn(name = "id_user")
public class Client extends User {

    @Column(name = "id_client", unique = true, length = 50)
    private String idClient;

    // OneToMany bidirectionnel avec Reservation (Ch.3)
    @OneToMany(mappedBy = "client",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();

    @OneToMany(mappedBy = "client",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Avis> avis = new ArrayList<>();

    public Client() {
        super();
        setRole("CLIENT");
    }

    public String getIdClient() {
        return idClient;
    }

    public void setIdClient(String id) {
        this.idClient = id;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> r) {
        this.reservations = r;
    }

    public List<Avis> getAvis() {
        return avis;
    }

    public void setAvis(List<Avis> avis) {
        this.avis = avis;
    }
}
