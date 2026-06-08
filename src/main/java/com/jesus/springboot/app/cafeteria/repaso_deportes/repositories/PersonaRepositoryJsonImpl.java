package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdDeporteInvalidoException;
import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdPersonaInvalidoException;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class PersonaRepositoryJsonImpl implements PersonaRepository{

    private ArrayList<Persona> personas;

    @Override
    public List<Persona> findAll() {
        if (personas == null){
            Resource resource = new ClassPathResource("/json/personas.json");
            ObjectMapper objectMapper = new ObjectMapper();

            try {
                personas = new ArrayList<>(Arrays.asList(objectMapper.readValue(resource.getFile(), Persona[].class)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return personas;
    }

    @Override
    public Persona findById(int id) {
        findAll();
        for(Persona p : personas){
            if(p.getIdPersona() == id){
                return p;
            }
        }
        throw new IdPersonaInvalidoException("El id ingresado es invalido");
    }

    @Override
    public Persona addPersona(Persona persona) {
        personas.add(persona);
        return persona;
    }

    @Override
    public Persona updateFacultad(int idPersona, String facultad) {
        findAll();
        Persona persona = findById(idPersona);
        persona.setFacultad(facultad);
        return persona;
    }

    @Override
    public Persona updateDeporte(int idPersona, int idDeporte) {
        findAll();
        Persona persona = findById(idPersona);
        persona.setIdDeporte(idDeporte);
        return persona;
    }

    @Override
    public Persona deletePersona(int idPersona) {
        findAll();
        for(Persona p : personas){
            if(p.getIdPersona() == idPersona){
                personas.remove(p);
                return p;
            }
        }
        throw new IdPersonaInvalidoException("La persona que quieres eliminar no existe");
    }

    @Override
    public List<Persona> filterByDeporte(int idDeporte) {
        ArrayList<Persona> filtradas = new ArrayList<>();

        for(Persona p : personas){
            if (p.getIdDeporte() == idDeporte){
                filtradas.add(p);
            }
        }

        return filtradas;
    }

    @Override
    public List<Persona> filterByFacultad(String facultad) {
        findAll();
        ArrayList<Persona> filtradas = new ArrayList<>();
        for(Persona p : personas){
            if (p.getFacultad().equals(facultad)) {
                filtradas.add(p);
            }
        }
        return filtradas;
    }

    @Override
    public List<Persona> filterBySinDeporte() {
        findAll();
        ArrayList<Persona> filtrados = new ArrayList<>();
        for (Persona p: personas){
            if (p.getIdDeporte() == 0){
                filtrados.add(p);
            }
        }

        return filtrados;
    }
}
