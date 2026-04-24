package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ImplUsuarioService implements UsuarioService {

    @Autowired
    private UsuarioRepository repository;




    @Override
    public ArrayList<Usuario> findAll() {
        return repository.findAll();
    }

    @Override
    public Usuario findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Usuario findByNombre(String nombre) {
        return repository.findByNombre(nombre);
    }

    @Override
    public Usuario createUsuario(Usuario usuario) {
        return repository.createUsuario(usuario);
    }
}
