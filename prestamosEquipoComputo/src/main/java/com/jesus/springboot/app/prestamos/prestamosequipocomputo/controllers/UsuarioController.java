package com.jesus.springboot.app.prestamos.prestamosequipocomputo.controllers;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;


    @GetMapping("/findAll")
    public ArrayList<Usuario> findAll(){
        return service.findAll();
    }

    @GetMapping("/findById/{id}")
    public Usuario findById(@PathVariable int id){
        return service.findById(id);
    }

    @GetMapping("/findByNombre/{nombre}")
    public Usuario findByNombre(@PathVariable String nombre){
        return service.findByNombre(nombre);
    }

    @PostMapping("/post")
    public Usuario createUsuario(@RequestBody Usuario usuario){
        return service.createUsuario(usuario);
    }







}
