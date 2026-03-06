package fr.ugaritic.hellospring.springemp.models;

import jakarta.persistence.*;

@Entity
@Table(name = "AVIONS_LIGNE")
public class Avion {

    @Id
    @Column(name = "ID_AL")
    private String id;

    @Column(name = "CONSTRUCTEUR")
    private String constructeur;

    @Column(name = "MODELE")
    private String modele;

    @Column(name = "NBREPASSMAX")
    private int nbrePassMax;

    public Avion() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getConstructeur() { return constructeur; }
    public void setConstructeur(String constructeur) { this.constructeur = constructeur; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public int getNbrePassMax() { return nbrePassMax; }
    public void setNbrePassMax(int nbrePassMax) { this.nbrePassMax = nbrePassMax; }
}