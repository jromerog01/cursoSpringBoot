package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;

import java.util.ArrayList;

public interface UsuarioRepository {

    public ArrayList<Usuario> findAll();
    public Usuario findById(int id);
    public Usuario findByNombre(String nombre);
    public Usuario createUsuario(Usuario usuario);


}
