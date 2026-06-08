package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.PersonaDTO;
import com.jesus.springboot.app.cafeteria.repaso_deportes.services.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/mapeadas")
    public List<PersonaDTO> mapeadas(){
        return service.getMapeados();
    }

    @PostMapping("/add")
    public Persona addPersona(@RequestBody Persona persona){
        return service.addPersona(persona);
    }
}
