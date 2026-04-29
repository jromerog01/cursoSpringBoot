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

    @GetMapping
    public ArrayList<Equipo> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Equipo findById(@PathVariable int id){
        return service.findById(id);
    }

    @PostMapping
    public Equipo createEquipo(@RequestBody Equipo equipo){
        return service.createEquipo(equipo);
    }

    @GetMapping("/estado")
    public ArrayList<Equipo> filterByEstado(@RequestParam boolean estado){

        return service.filterByEstado(estado);
    }

    @GetMapping("/categoria")
    public ArrayList<Equipo> filterByCategoria(@RequestParam String categoria){
        return service.filterByCategoria(categoria);
    }

    @PatchMapping("/{id}/nombre")
    public Equipo updateNombre(@PathVariable int id, @RequestBody String nuevoNombre){
        return service.updateNombre(id, nuevoNombre);
    }


}
