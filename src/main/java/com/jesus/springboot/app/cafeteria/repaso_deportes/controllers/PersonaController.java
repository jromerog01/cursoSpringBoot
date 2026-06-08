package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.PersonaDTO;
import com.jesus.springboot.app.cafeteria.repaso_deportes.services.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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

    @GetMapping("/update/facultad/{idPersona}/{facultad}")
    public Persona updateFacultad (@PathVariable int idPersona, @PathVariable String facultad){
        return service.updateFacultad(idPersona, facultad);
    }

    @PutMapping("/update/deporte/{idPersona}/{idDeporte}")
    public Persona updateDeporte (@PathVariable int idPersona, @PathVariable int idDeporte){
        return service.updateDeporte(idPersona, idDeporte);
    }

    @PutMapping("/delete/{idPersona}")
    public Persona deletePersona(@PathVariable int idPersona) {
        return service.deletePersona(idPersona);
    }


    @GetMapping("/filter/deporte/{idDeporte}")
    public List<PersonaDTO> filterByDeporte(@PathVariable int idDeporte){
        return service.filterByDeporte(idDeporte);
    }

    @GetMapping("/filter/facultad/{facultad}")
    public List<Persona> filterByFacultad(@PathVariable String facultad){
        return service.filterByFacultad(facultad);
    }

    @GetMapping("/filter/deporte/0")
    public List<Persona> filterBySinDeporte(){
        return service.filterBySinDeporte();
    }

}
