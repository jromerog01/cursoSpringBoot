package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.implementations;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.exceptions.IdPersonaInvalido;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories.PersonaRepository;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.PersonaService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImplPersonaService implements PersonaService {

    @Autowired
    private PersonaRepository repository;

    @Override
    public List<Persona> findAll() {
        return (List<Persona>) repository.findAll();
    }

    @Override
    @Transactional
    public Persona save(Persona persona) {
        return repository.save(persona);
    }

    public Persona findById(int id){
        Optional<Persona> persona = repository.findById(id);

        if (persona.isPresent()){
            return persona.get();
        }
        throw new IdPersonaInvalido("No es posible encontar a tu persona. Revisa tu IdPersona");
    }
}
