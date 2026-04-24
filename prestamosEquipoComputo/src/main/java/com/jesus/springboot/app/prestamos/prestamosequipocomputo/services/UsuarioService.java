package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;

import java.util.ArrayList;

public interface UsuarioService {

    public ArrayList<Usuario> findAll();
    public Usuario findById(int id);
    public Usuario findByNombre(String nombre);
    public Usuario createUsuario(Usuario usuario);

}
