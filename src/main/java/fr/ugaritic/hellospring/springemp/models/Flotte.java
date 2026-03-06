package fr.ugaritic.hellospring.springemp.models;

import jakarta.persistence.*;

@Entity
@Table(name = "FLOTTES_PASSAGERS")
public class Flotte {

    @Id
    @Column(name = "ID_FPASS")
    private String id;

    @Column(name = "NOMBRE")
    private int nombre;

    // Relazione con la Compagnia
    @ManyToOne
    @JoinColumn(name = "ID_COMPAGNIE")
    private Compagnie compagnie;

    // Relazione con l'Aereo
    @ManyToOne
    @JoinColumn(name = "ID_AL")
    private Avion avion;


    public Flotte() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getNombre() { return nombre; }
    public void setNombre(int nombre) { this.nombre = nombre; }
    public Compagnie getCompagnie() { return compagnie; }
    public void setCompagnie(Compagnie compagnie) { this.compagnie = compagnie; }
    public Avion getAvion() { return avion; }
    public void setAvion(Avion avion) { this.avion = avion; }
}