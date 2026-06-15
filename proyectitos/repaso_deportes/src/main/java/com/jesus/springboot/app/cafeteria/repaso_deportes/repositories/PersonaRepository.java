package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;

import java.util.List;

public interface PersonaRepository {

    public List<Persona> findAll();
    public Persona findById(int id);
    public Persona addPersona(Persona persona);
    public Persona updateFacultad (int idPersona, String facultad);
    public Persona updateDeporte (int idPersona, int idDeporte);
    public Persona deletePersona (int idPersona);
    public List<Persona> filterByDeporte(int idDeporte);
    public List<Persona> filterByFacultad(String facultad);
    public List<Persona> filterBySinDeporte();


}
