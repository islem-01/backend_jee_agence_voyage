package com.agence.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "commentaires")
@PrimaryKeyJoinColumn(name = "id_avis")
public class Commentaire extends Avis {

    // ✅ CORRECTION BUG 6 : suppression de @GeneratedValue sur un champ non-@Id
    // La clé primaire est id_avis (héritée via @PrimaryKeyJoinColumn)
    @Column(columnDefinition = "TEXT")
    private String texte;

    public Commentaire() {
    }

    public String getTexte() { return texte; }
    public void setTexte(String t) { this.texte = t; }
}
