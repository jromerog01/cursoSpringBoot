package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.PersonaDTO;

import java.util.List;

public interface PersonaService {

    public List<Persona> findAll();
    public Persona findById(int id);
    public List<PersonaDTO> getMapeados();
    public Persona addPersona(Persona persona);
    public Persona updateFacultad (int idPersona, String facultad);
    public Persona updateDeporte (int idPersona, int idDeporte);
    public Persona deletePersona(int idPersona);
    public List<PersonaDTO> filterByDeporte(int idDeporte);
    public List<Persona> filterByFacultad(String facultad);
    public List<Persona> filterBySinDeporte();

    }
