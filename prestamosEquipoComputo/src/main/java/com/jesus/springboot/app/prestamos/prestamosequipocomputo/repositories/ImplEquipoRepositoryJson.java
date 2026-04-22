package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class ImplEquipoRepositoryJson implements EquipoRepository {

    private ArrayList<Equipo> equipos = findAll();

    @Override
    public ArrayList<Equipo> findAll() {
        if (equipos == null) {
            Resource resource = new ClassPathResource("/json/equipos.json");
            ObjectMapper objectMapper = new ObjectMapper();

            try {
                equipos = new ArrayList<>(Arrays.asList(objectMapper.readValue(resource.getFile(), Equipo[].class)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return equipos;
    }

    @Override
    public Equipo findById(int id) {
        for (Equipo e : equipos){
            if (e.getId() == id){
                return e;
            }
        }
        throw new IllegalArgumentException();
    }

    @Override
    public Equipo createEquipo(Equipo equipo) {
        equipos.add(equipo);
        return equipo;
    }

    @Override
    public ArrayList<Equipo> filterByEstado(boolean estado) {
        return new ArrayList<>(equipos.stream().filter(x -> x.getEstado() == estado).toList());
    }

    @Override
    public ArrayList<Equipo> filterByCategoria(String categoria) {
        return new ArrayList<>(equipos.stream().filter(x -> x.getCategoria().equals(categoria)).toList());
    }



}
