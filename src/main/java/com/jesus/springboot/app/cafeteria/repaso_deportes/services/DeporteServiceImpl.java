package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeporteServiceImpl implements DeporteService {

    @Autowired
    private DeporteRepository repository;

    @Override
    public List<Deporte> findAll() {
        return repository.findAll();
    }

    @Override
    public Deporte findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Deporte addDeporte(Deporte deporte) {
        return repository.addDeporte(deporte);
    }
}
