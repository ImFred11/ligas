package com.ad.ligas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "entrenadores")
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private Integer calificacion;

    private Integer titulos;

    @OneToOne(mappedBy = "entrenador")
    private Equipo equipo;

    public Entrenador() {}

    public Entrenador(String nombre, Integer calificacion, Integer titulos) {
        this.nombre = nombre;
        this.calificacion = calificacion;
        this.titulos = titulos;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public Integer getCalificacion() { return calificacion; }
    public Integer getTitulos() { return titulos; }
    public Equipo getEquipo() { return equipo; }

    public void setId(Integer id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCalificacion(Integer calificacion) { this.calificacion = calificacion; }
    public void setTitulos(Integer titulos) { this.titulos = titulos; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    @Override
    public String toString() {
        return "Entrenador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", calificacion=" + calificacion +
                ", titulos=" + titulos +
                '}';
    }
}