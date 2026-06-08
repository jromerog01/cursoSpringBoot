package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;

import java.util.List;

public interface PersonaService {

    public List<Persona> findAll();
    public Persona findById(int id);
}
