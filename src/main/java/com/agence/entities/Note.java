package com.agence.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
@PrimaryKeyJoinColumn(name = "id_avis")
public class Note extends Avis {

    // ✅ CORRECTION BUG 6 : suppression de @GeneratedValue sur un champ non-@Id
    // La clé primaire est id_avis (héritée via @PrimaryKeyJoinColumn)
    private int valeur;   // 1 à 5

    public Note() {
    }

    public int getValeur() { return valeur; }
    public void setValeur(int v) { this.valeur = v; }
}
