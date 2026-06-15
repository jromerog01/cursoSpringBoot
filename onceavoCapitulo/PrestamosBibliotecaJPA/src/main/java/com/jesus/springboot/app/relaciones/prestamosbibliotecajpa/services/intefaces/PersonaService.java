package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;

import java.util.List;

public interface PersonaService {

    List<Persona> findAll();
    Persona save(Persona persona);
    public Persona findById(int id);


}
