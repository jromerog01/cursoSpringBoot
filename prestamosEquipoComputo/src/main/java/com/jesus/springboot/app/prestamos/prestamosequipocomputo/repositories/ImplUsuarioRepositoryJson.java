package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.exceptions.IdUsusarioInvalidoException;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class ImplUsuarioRepositoryJson implements UsuarioRepository {

    private ArrayList<Usuario> usuarios = findAll();

    @Override
    public ArrayList<Usuario> findAll() {
        if (usuarios == null){
            Resource resource = new ClassPathResource("/json/usuarios.json");
            ObjectMapper objectMapper = new ObjectMapper();

            try {
                usuarios = new ArrayList<>(Arrays.asList(objectMapper.readValue(resource.getFile(), Usuario[].class)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return usuarios;
    }

    @Override
    public Usuario findById(int id) {
        for (Usuario u : usuarios){
            if (u.getId() == id){
                return u;
            }
        }
        throw new IdUsusarioInvalidoException("No existe, desde repositorio");
    }

    @Override
    public Usuario findByNombre(String nombre) {
        for (Usuario u : usuarios){
            if (u.getNombre().toLowerCase().contains(nombre.toLowerCase())){
                return u;
            }
        }
        throw new IdUsusarioInvalidoException("No existe, desde repositorio");
    }

    @Override
    public Usuario createUsuario(Usuario usuario) {
        usuarios.add(usuario);
        return usuario;
    }
}
