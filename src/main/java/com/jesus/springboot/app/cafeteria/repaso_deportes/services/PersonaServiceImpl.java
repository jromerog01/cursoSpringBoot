package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository repository;

    @Override
    public List<Persona> findAll() {
        return repository.findAll();
    }

    @Override
    public Persona findById(int id) {
        return repository.findById(id);
    }


}
