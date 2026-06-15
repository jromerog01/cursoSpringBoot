package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.controllers;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Cuenta;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaController {


    @Autowired
    private PersonaService service;

    @GetMapping
    public List<Persona> findAll(){
        return service.findAll();
    }

    @PostMapping
    public Persona save(@RequestBody Persona persona){
        return service.save(persona);
    }

    @GetMapping("/{idPersona}")
    public Persona findById(@PathVariable int idPersona){
        return service.findById(idPersona);
    }
}
