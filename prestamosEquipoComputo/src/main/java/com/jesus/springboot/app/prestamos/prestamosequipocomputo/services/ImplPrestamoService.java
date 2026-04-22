package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.PrestamoDTO;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.EquipoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.PrestamoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ImplPrestamoService implements PrestamoService {

    @Autowired
    private PrestamoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private ArrayList<Usuario> usuarios;

    private ArrayList<PrestamoDTO> prestamosDTO;


    @Override
    public ArrayList<Prestamo> findAll() {
        ArrayList<Usuario> usuarios = usuarioRepository.findAll();

        return null;
    }

    @Override
    public Prestamo findById(int id) {
        return null;
    }
}
