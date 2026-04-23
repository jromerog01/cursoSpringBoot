package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class ImplPrestamoRepositoryJson implements  PrestamoRepository{

    private ArrayList<Prestamo> prestamos;

    @Override
    public ArrayList<Prestamo> findAll() {
        if (prestamos == null){
            Resource resource = new ClassPathResource("json/prestamos.json");
            ObjectMapper objectMapper = new ObjectMapper();

            try {
                prestamos = new ArrayList<>(Arrays.asList(objectMapper.readValue(resource.getFile(), Prestamo[].class)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return prestamos;
    }

    @Override
    public Prestamo findById(int id) {
        for (Prestamo p : prestamos){
            if(p.getId() == id){
                return p;
            }
        }

        throw new IllegalArgumentException();
    }

    @Override
    public Prestamo addPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
        return prestamo;
    }
}
