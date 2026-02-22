package com.ad.ligas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String posicion;

    @Column(name = "valor_mercado")
    private Double valorMercado;

    private Integer goles;

    private String nacionalidad;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    public Jugador() {}

    public Jugador(String nombre, String posicion, Double valorMercado, Integer goles, String nacionalidad) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.valorMercado = valorMercado;
        this.goles = goles;
        this.nacionalidad = nacionalidad;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPosicion() { return posicion; }
    public Double getValorMercado() { return valorMercado; }
    public Integer getGoles() { return goles; }
    public String getNacionalidad() { return nacionalidad; }
    public Equipo getEquipo() { return equipo; }

    public void setId(Integer id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPosicion(String posicion) { this.posicion = posicion; }
    public void setValorMercado(Double valorMercado) { this.valorMercado = valorMercado; }
    public void setGoles(Integer goles) { this.goles = goles; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    @Override
    public String toString() {
        return "Jugador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", posicion='" + posicion + '\'' +
                ", valorMercado=" + valorMercado +
                ", goles=" + goles +
                ", nacionalidad='" + nacionalidad + '\'' +
                '}';
    }
}