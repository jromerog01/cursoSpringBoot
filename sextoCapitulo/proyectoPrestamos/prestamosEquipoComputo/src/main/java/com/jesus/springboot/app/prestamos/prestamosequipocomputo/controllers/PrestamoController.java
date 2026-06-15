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
    private PrestamoService service;

    @GetMapping
    public ArrayList<PrestamoDTO> findAll(){
        service.mapPrestamos();
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PrestamoDTO findById(@PathVariable int id){
        return service.findById(id);
    }


    @GetMapping("/activos")
    public ArrayList<PrestamoDTO> findPrestamosActivos(){
        service.mapPrestamos();
        return service.findPrestamosActivos();
    }

    @GetMapping("/usuario/{idUsuario}")
    public ArrayList<PrestamoDTO> findByUsuario(@PathVariable int idUsuario){
        return service.findByIdUsuario(idUsuario);
    }

    @GetMapping("/raw")
    public ArrayList<Prestamo> getRaw(){
        return service.getPrestamos();
    }

    @PatchMapping("/devolver")
    public ArrayList<PrestamoDTO> devolverPrestamo(@RequestParam int idUsuario, @RequestParam int idEquipo){
        return service.devolverPrestamo(idUsuario, idEquipo);
    }


    @PostMapping
    public Prestamo addPrestamo(@RequestBody Prestamo prestamo){
        return service.addPrestamo(prestamo);
    }




}
