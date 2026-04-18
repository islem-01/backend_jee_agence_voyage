package com.agence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "promotions")
public class Promotion implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promotion")
    private int idPromotion;

    @Column(name = "prix_initial")
    private double prixInitial;

    @Column(name = "prix_promotion")
    private double prixPromotion;

    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_chambre")
    private Chambre chambre;

    public Promotion() {
    }

    public Promotion(double prixInitial, double prixPromotion,
                     Date dateDebut, Date dateFin, Chambre chambre) {
        this.prixInitial = prixInitial;
        this.prixPromotion = prixPromotion;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.chambre = chambre;
    }

    public int getIdPromotion() {
        return idPromotion;
    }

    public void setIdPromotion(int id) {
        this.idPromotion = id;
    }

    public double getPrixInitial() {
        return prixInitial;
    }

    public void setPrixInitial(double p) {
        this.prixInitial = p;
    }

    public double getPrixPromotion() {
        return prixPromotion;
    }

    public void setPrixPromotion(double p) {
        this.prixPromotion = p;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date d) {
        this.dateDebut = d;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date d) {
        this.dateFin = d;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public void setChambre(Chambre c) {
        this.chambre = c;
    }
}
