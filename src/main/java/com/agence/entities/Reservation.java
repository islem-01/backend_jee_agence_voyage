package com.agence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

/**
 * Entité Reservation.
 * ManyToOne vers Client et vers Chambre
 */
@Entity
@Table(name = "reservations")
public class Reservation implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservation")
    private int idReservation;

    @Column(name = "date_reservation")
    @Temporal(TemporalType.DATE)
    private Date dateReservation;

    @Column(name = "date_arrivee")
    @Temporal(TemporalType.DATE)
    private Date dateArrivee;

    @Column(name = "date_depart")
    @Temporal(TemporalType.DATE)
    private Date dateDepart;

    @Column(name = "nombre_personnes")
    private int nombrePersonnes;

    // "EN_ATTENTE" | "CONFIRMEE" | "ANNULEE"
    @Column(length = 20)
    private String statut = "EN_ATTENTE";

    // ManyToOne vers Client (côté fils)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_client")
    private Client client;

    // ManyToOne vers Chambre (côté fils)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_chambre")
    private Chambre chambre;

    // ✅ CORRECTION BUG 1 : constructeur no-arg obligatoire pour JPA
    public Reservation() {
    }

    public Reservation(Date dateReservation, Date dateArrivee,
                       Date dateDepart, int nombrePersonnes,
                       Client client, Chambre chambre) {
        this.dateReservation = dateReservation;
        this.dateArrivee = dateArrivee;
        this.dateDepart = dateDepart;
        this.nombrePersonnes = nombrePersonnes;
        this.client = client;
        this.chambre = chambre;
    }

    // ── getters / setters ──────────────────────────────────────────────
    public int getIdReservation() { return idReservation; }
    public void setIdReservation(int id) { this.idReservation = id; }

    public Date getDateReservation() { return dateReservation; }
    public void setDateReservation(Date d) { this.dateReservation = d; }

    public Date getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(Date d) { this.dateArrivee = d; }

    public Date getDateDepart() { return dateDepart; }
    public void setDateDepart(Date d) { this.dateDepart = d; }

    public int getNombrePersonnes() { return nombrePersonnes; }
    public void setNombrePersonnes(int n) { this.nombrePersonnes = n; }

    public String getStatut() { return statut; }
    public void setStatut(String s) { this.statut = s; }

    public Client getClient() { return client; }
    public void setClient(Client c) { this.client = c; }

    public Chambre getChambre() { return chambre; }
    public void setChambre(Chambre c) { this.chambre = c; }
}
