package com.jesus.springboot.app.prestamos.prestamosequipocomputo.controllers;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private EquipoService service;

    @GetMapping("/findAll")
    public ArrayList<Equipo> findAll(){
        return service.findAll();
    }

    @GetMapping("/findById/{id}")
    public Equipo findById(@PathVariable int id){
        return service.findById(id);
    }

    @PostMapping("/post")
    public Equipo createEquipo(@RequestBody Equipo equipo){
        return service.createEquipo(equipo);
    }

    @GetMapping("/estado/{estado}")
    public ArrayList<Equipo> filterByEstado(@PathVariable boolean estado){

        return service.filterByEstado(estado);
    }

    @GetMapping("/categoria/{categoria}")
    public ArrayList<Equipo> filterByCategoria(@PathVariable String categoria){
        return service.filterByCategoria(categoria);
    }

    @PutMapping("/update/{id}/{nuevoNombre}")
    public Equipo updateNombre(@PathVariable int id, @PathVariable @RequestBody String nuevoNombre){
        return service.updateNombre(id, nuevoNombre);
    }


}
