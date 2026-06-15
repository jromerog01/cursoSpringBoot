package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Embedded
    private Embeddings embeddings = new Embeddings();

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    @ManyToOne
    @JoinColumn(name = "cuenta_id")
    private Cuenta cuenta;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Libro libro;

    @Column(name = "fecha_inicio_prestamo")
    private LocalDate fechaInicioPrestamo;

    public Prestamo(Cuenta cuenta, Libro libro) {
        this.cuenta = cuenta;
        this.libro = libro;
    }

    public Prestamo() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public LocalDate getFechaInicioPrestamo() {
        return fechaInicioPrestamo;
    }

    public void setFechaInicioPrestamo(LocalDate fechaInicioPrestamo) {
        this.fechaInicioPrestamo = fechaInicioPrestamo;
    }

    public LocalDate getFechaCreacion(){
        return embeddings != null ? embeddings.getFechaCreacion() : null;
    }

    public void setFechaCreacion(LocalDate fechaCreacion){
        getOrCreateEmbeddings().setFechaCreacion(fechaCreacion);
    }

    @PrePersist
    @PreUpdate
    private void inicializarEmbeddings() {
        Embeddings embeddings = getOrCreateEmbeddings();
        if (embeddings.getFechaCreacion() == null) {
            embeddings.guardarFechaCreacion();
        }
    }

    private Embeddings getOrCreateEmbeddings() {
        if (embeddings == null) {
            embeddings = new Embeddings();
        }
        return embeddings;
    }
}
