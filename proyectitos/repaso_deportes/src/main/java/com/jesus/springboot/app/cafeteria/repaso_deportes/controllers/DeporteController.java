package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import com.jesus.springboot.app.cafeteria.repaso_deportes.services.DeporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deportes")
public class DeporteController {

    @Autowired
    private DeporteService service;

    @GetMapping("/findAll")
    public List<Deporte> findAll(){
        return service.findAll();
    }

    @GetMapping("/findById/{id}")
    public Deporte findById(@PathVariable int id){
        return service.findById(id);
    }

    @PostMapping("/add")
    public Deporte addDeporte(@RequestBody Deporte deporte){
        return service.addDeporte(deporte);
    }

    @PutMapping("/update/{idDeporte}/{institucion}")
    public Deporte updateInstitucion(@PathVariable int idDeporte, @PathVariable String institucion){
        return service.updateInstitucion(idDeporte, institucion);
    }

    @DeleteMapping("/delete/{idDeporte}")
    public Deporte deleteDeporte(@PathVariable int idDeporte){
        return service.deleteDeporte(idDeporte);

    }

}
