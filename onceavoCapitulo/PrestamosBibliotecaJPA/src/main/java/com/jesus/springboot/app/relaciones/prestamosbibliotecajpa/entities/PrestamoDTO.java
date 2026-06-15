package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities;

import java.time.LocalDate;

public class PrestamoDTO {

    private String nombreCompleto;
    private String username;
    private String libro;
    private LocalDate fechaInicio;

    public PrestamoDTO(String nombreCompleto, String username, String libro, LocalDate fechaInicio) {
        this.nombreCompleto = nombreCompleto;
        this.username = username;
        this.libro = libro;
        this.fechaInicio = fechaInicio;
    }

    public PrestamoDTO() {
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLibro() {
        return libro;
    }

    public void setLibro(String libro) {
        this.libro = libro;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
}
