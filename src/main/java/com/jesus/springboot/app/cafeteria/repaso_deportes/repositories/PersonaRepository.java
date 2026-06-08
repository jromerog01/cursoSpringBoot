package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;

import java.util.List;

public interface PersonaRepository {

    public List<Persona> findAll();
    public Persona findById(int id);
    public Persona addPersona(Persona persona);
}
