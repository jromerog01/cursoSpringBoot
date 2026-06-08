package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdPersonaInvalidoException;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import org.apache.catalina.webresources.FileResource;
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
public class PersonaRepositoryJSONImpl implements PersonaRepository{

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
        for(Persona p : personas){
            if(p.getIdPersona() == id){
                return p;
            }
        }
        throw new IdPersonaInvalidoException("El id ingresado es invalido");
    }


}
