package com.ad.ligas.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_equipo", nullable = false)
    private String nombreEquipo;

    private String ciudad;

    @ManyToOne
    @JoinColumn(name = "id_liga")
    private Liga liga;

    @OneToOne
    @JoinColumn(name = "id_entrenador", unique = true)
    private Entrenador entrenador;

    @OneToMany(mappedBy = "equipo")
    private List<Jugador> jugadores = new ArrayList<>();

    public Equipo() {}

    public Equipo(String nombreEquipo, String ciudad) {
        this.nombreEquipo = nombreEquipo;
        this.ciudad = ciudad;
    }

    public Integer getId() { return id; }
    public String getNombreEquipo() { return nombreEquipo; }
    public String getCiudad() { return ciudad; }
    public Liga getLiga() { return liga; }
    public Entrenador getEntrenador() { return entrenador; }
    public List<Jugador> getJugadores() { return jugadores; }

    public void setId(Integer id) { this.id = id; }
    public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = nombreEquipo; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setLiga(Liga liga) { this.liga = liga; }
    public void setEntrenador(Entrenador entrenador) { this.entrenador = entrenador; }
    public void setJugadores(List<Jugador> jugadores) { this.jugadores = jugadores; }

    @Override
    public String toString() {
        return "Equipo{" +
                "id=" + id +
                ", nombreEquipo='" + nombreEquipo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }
}