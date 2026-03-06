package fr.ugaritic.hellospring.springemp.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "COMPAGNIES_AERIENNES")
public class Compagnie {

    @Id
    @Column(name = "ID_COMPAGNIE")
    // @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comp_seq")
    // @SequenceGenerator(name = "comp_seq", sequenceName = "SEQ_COMPAGNIE", allocationSize = 1)
    private String id;

    @Column(name = "NOM")
    private String nom;

    @OneToMany(mappedBy = "compagnie")
    private List<Flotte> flottes;

    public Compagnie() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Flotte> getFlottes() {
        return flottes;
    }

    public void setFlottes(List<Flotte> flottes) {
        this.flottes = flottes;
    }
}