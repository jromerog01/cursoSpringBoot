package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.implementations;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.CrearCuentaDTO;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Cuenta;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.exceptions.IdCuentaInvalido;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories.CuentaRepository;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories.PersonaRepository;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.CuentaService;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.PersonaService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImplCuentaService implements CuentaService {

    @Autowired
    private CuentaRepository repository;

    @Autowired
    private PersonaService personaService;

    @Override
    @Transactional
    public List<Cuenta> findAll() {
        return (List<Cuenta>) repository.findAll();
    }

    @Override
    public Cuenta crearCuenta(int idPersona, CrearCuentaDTO cuenta) {
        Persona persona = personaService.findById(idPersona);
        Cuenta cuentaCreada = new Cuenta(cuenta.getUsername(), cuenta.getEmail(), cuenta.getPassword(), persona);

        return repository.save(cuentaCreada);
    }

    @Override
    public Cuenta findById(int id) {
        Optional<Cuenta> cuenta = repository.findById(id);

        if(cuenta.isPresent()){
            return cuenta.get();
        }

        throw new IdCuentaInvalido("El id de tu cuenta ingresada es invalido, intentalo nuevamente");
    }
}
