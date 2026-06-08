package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.services.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    @Autowired
    private PersonaService service;

    @GetMapping("/findAll")
    public List<Persona> findAll(){
        return service.findAll();
    }

    @GetMapping("findById/{id}")
    public Persona findById(@PathVariable int id){
        return service.findById(id);
    }

}
