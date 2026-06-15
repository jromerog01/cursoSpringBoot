package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities;

import jakarta.persistence.Embeddable;

import java.time.LocalDate;

@Embeddable
public class Embeddings {

    private LocalDate fechaCreacion;

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void guardarFechaCreacion(){
        this.fechaCreacion = LocalDate.now();
    }
}
