package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities;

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

    @OneToOne
    @JoinColumn(name = "persona_id")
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
        return embeddings.getFechaCreacion();
    }

    public void setFechaCreacion(LocalDate fechaCreacion){
        this.embeddings.setFechaCreacion(fechaCreacion);
    }
}
