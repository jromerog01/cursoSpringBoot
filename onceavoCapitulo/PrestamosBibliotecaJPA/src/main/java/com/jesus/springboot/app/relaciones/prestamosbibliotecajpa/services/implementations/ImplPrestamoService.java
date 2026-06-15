package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.implementations;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.*;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.exceptions.IdPrestamoInvalido;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories.PrestamoRepository;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.CuentaService;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.LibroService;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ImplPrestamoService implements PrestamoService {

    @Autowired
    private PrestamoRepository repository;

    @Autowired
    private CuentaService cuentaService;

    @Autowired
    private LibroService libroService;

    @Override
    public List<PrestamoDTO> findAll() {
        List<Prestamo> prestamosRaw = repository.findAllFormat();
        List<PrestamoDTO> prestamosFormat = new ArrayList<>();

        for(Prestamo p : prestamosRaw){
            Persona persona = p.getCuenta().getPersona();
            Cuenta cuenta = p.getCuenta();
            Libro libro = p.getLibro();

            prestamosFormat.add(new PrestamoDTO(
                    persona.getNombre() + " " + persona.getApellido(),
                    cuenta.getUsername(),
                    libro.getNombre(),
                    p.getFechaCreacion()
            ));
        }

        return prestamosFormat;
    }

    @Override
    public Prestamo findById(int id) {
        Optional<Prestamo> prestamo = repository.findById(id);

        if (prestamo.isPresent()){
            return prestamo.get();
        }
        throw new IdPrestamoInvalido("Tu prestamo no existe, revisa el idPrestamo");

    }

    @Override
    public PrestamoDTO crearPrestamo(int idCuenta, int idLibro) {
        Cuenta cuenta = cuentaService.findById(idCuenta);
        Libro libro = libroService.findById(idLibro);

        Prestamo prestamo = new Prestamo(cuenta, libro);
        Persona personaPrestamo = cuenta.getPersona();
        repository.save(prestamo);

        return new PrestamoDTO(
                personaPrestamo.getNombre() + " " + personaPrestamo.getApellido(),
                cuenta.getUsername(),
                libro.getNombre(),
                prestamo.getFechaCreacion()
        );
    }
}
