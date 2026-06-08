package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import com.jesus.springboot.app.cafeteria.repaso_deportes.services.DeporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
