package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cuentas")
public class Cuenta {

    @Embedded
    private Embeddings embeddings = new Embeddings();

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    private String username;
    private String email;
    private String password;

    @OneToOne(orphanRemoval = true)
    @JoinColumn(name = "persona_id")
    @JsonIgnoreProperties("cuenta")
    private Persona persona;

    public Cuenta(String username, String email, String password, Persona persona) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.persona = persona;
    }

    public Cuenta() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public LocalDate getFechaCreacion(){
        return embeddings != null ? embeddings.getFechaCreacion() : null;
    }

    public void setFechaCreacion(LocalDate fechaCreacion){
        getOrCreateEmbeddings().setFechaCreacion(fechaCreacion);
    }

    @PrePersist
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
