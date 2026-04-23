package com.jesus.springboot.app.prestamos.prestamosequipocomputo.controllers;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.PrestamoDTO;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.ImplPrestamoService;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private ImplPrestamoService service;

    @GetMapping("/findAll")
    public ArrayList<PrestamoDTO> findAll(){
        service.mapPrestamos();
        return service.findAll();
    }

    @PostMapping("/post")
    public Prestamo addPrestamo(@RequestBody Prestamo prestamo){
        return service.addPrestamo(prestamo);
    }

    @GetMapping("/raw")
    public ArrayList<Prestamo> getRaw(){
        return service.getPrestamos();
    }



}
