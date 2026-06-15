package com.jesus.springboot.app.jpa.mascotasjpa.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "mascota")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    private String nombre;
    private String tipo;
    private String raza;
    private int anios;

    public Mascota() {
    }

    public Mascota(int id, String nombre, String tipo, String raza, int anios) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.raza = raza;
        this.anios = anios;
    }

    public Mascota(String nombre, String tipo, String raza, int anios) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.raza = raza;
        this.anios = anios;
    }

    public Mascota(String nombre, String raza) {
        this.nombre = nombre;
        this.raza = raza;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getAnios() {
        return anios;
    }

    public void setAnios(int anios) {
        this.anios = anios;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[id: " + id + ", ");
        sb.append("nombre: " + nombre + ", ");
        sb.append("tipo: " + tipo + ", ");
        sb.append("raza: " + raza + ", ");
        sb.append("años: " + anios + "], \n");



        return sb.toString();
    }
}
