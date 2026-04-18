package com.agence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
/**
 * Superclasse Avis  → Note et Commentaire héritent (JOINED)
 */
@Entity
@Table(name = "avis")
@Inheritance(strategy = InheritanceType.JOINED)
public class Avis implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_avis")
    private int idAvis;

    @Column(name = "date_avis")
    @Temporal(TemporalType.DATE)
    private Date dateAvis;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_client")
    private Client client;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_hotel")
    private Hotel hotel;

    public Avis() {
    }

    public int getIdAvis() {
        return idAvis;
    }

    public void setIdAvis(int id) {
        this.idAvis = id;
    }

    public Date getDateAvis() {
        return dateAvis;
    }

    public void setDateAvis(Date d) {
        this.dateAvis = d;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client c) {
        this.client = c;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel h) {
        this.hotel = h;
    }
}
