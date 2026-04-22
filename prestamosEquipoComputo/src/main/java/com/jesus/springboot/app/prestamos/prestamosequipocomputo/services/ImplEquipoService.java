package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.EquipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ImplEquipoService implements EquipoService {

    @Autowired
    private EquipoRepository repository;

    @Override
    public ArrayList<Equipo> findAll() {
        return repository.findAll();
    }

    @Override
    public Equipo findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Equipo createEquipo(Equipo equipo) {
        return repository.createEquipo(equipo);
    }

    @Override
    public ArrayList<Equipo> filterByEstado(boolean estado) {
        return repository.filterByEstado(estado);
    }

    @Override
    public ArrayList<Equipo> filterByCategoria(String categoria) {
        return repository.filterByCategoria(categoria.toLowerCase());
    }

    @Override
    public Equipo updateNombre(int id, String nuevoNombre) {
        Equipo buscado = findById(id);
        buscado.setNombre(nuevoNombre);

        return buscado;
    }
}
