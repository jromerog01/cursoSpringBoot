package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.*;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.EquipoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.PrestamoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;

@Service
@SessionScope
public class ImplPrestamoService implements PrestamoService {

    private PrestamoRepository repository;
    private UsuarioRepository usuarioRepository;
    private EquipoRepository equipoRepository;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Equipo> equipos;
    private ArrayList<Prestamo> prestamos;


    private ArrayList<PrestamoMapper> prestamosMapped;


    @Autowired
    public ImplPrestamoService(@Autowired PrestamoRepository repository,
                               @Autowired UsuarioRepository usuarioRepository,
                               @Autowired EquipoRepository equipoRepository,
                               @Autowired ArrayList<Usuario> usuarios,
                               @Autowired ArrayList<Equipo> equipos,
                               @Autowired ArrayList<Prestamo> prestamos) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.equipoRepository = equipoRepository;
        this.usuarios = usuarios;
        this.equipos = equipos;
        this.prestamos = prestamos;
        this.prestamosMapped = new ArrayList<>();
        mapPrestamos();
    }



    @Override
    public Prestamo findById(int id) {
        return repository.findById(id);
    }


    @Override
    public ArrayList<PrestamoDTO> findAll() {
        return getPrestamosDTO();
    }



    @Override
    public Prestamo addPrestamo(Prestamo prestamo) {
        return repository.addPrestamo(prestamo);
    }


    public void mapPrestamos() {
//        ArrayList<Prestamo> clonada = (ArrayList<Prestamo>) prestamos.clone();


        ArrayList<Integer> index = new ArrayList<>();
        for (PrestamoMapper pm : prestamosMapped){
            index.add(pm.getId());
        }


        for (Prestamo p : prestamos){
            int idPrestamo = p.getId();
            int idUsuario = p.getIdUsuario();
            int idEquipo = p.getIdEquipo();

            if ( !(index.contains(idPrestamo)) ) {
                prestamosMapped.add(new PrestamoMapper(idPrestamo,
                        usuarioRepository.findById(idUsuario),
                        equipoRepository.findById(idEquipo),
                        p.getDate()));

            }
        }
    }


    private ArrayList<PrestamoDTO> getPrestamosDTO(){
        ArrayList<PrestamoDTO> prestamosDTO = new ArrayList<>();

        for (PrestamoMapper p : prestamosMapped){
            prestamosDTO.add(new PrestamoDTO(
                    p.getId(),
                    p.getUsuario().getNombre(),
                    p.getEquipo().getNombre(),
                    p.getDate()
            ));
        }

        return prestamosDTO;
    }

    public ArrayList<Prestamo> getPrestamos(){
        return prestamos;
    }

}
