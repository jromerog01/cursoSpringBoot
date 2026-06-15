package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.exceptions.*;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.*;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.EquipoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.PrestamoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.management.ThreadDumpEndpoint;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;

@Service
@SessionScope
public class ImplPrestamoService implements PrestamoService {

    private final ThreadDumpEndpoint threadDumpEndpoint;
    private PrestamoRepository repository;
    private UsuarioRepository usuarioRepository;
    private EquipoRepository equipoRepository;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Equipo> equipos;
    private ArrayList<Prestamo> prestamos;
    private Environment environment;

    private ArrayList<PrestamoMapper> prestamosMapped;


    @Autowired
    public ImplPrestamoService(@Autowired PrestamoRepository repository,
                               @Autowired UsuarioRepository usuarioRepository,
                               @Autowired EquipoRepository equipoRepository,
                               @Autowired ArrayList<Usuario> usuarios,
                               @Autowired ArrayList<Equipo> equipos,
                               @Autowired ArrayList<Prestamo> prestamos, ThreadDumpEndpoint threadDumpEndpoint,
                               @Autowired Environment environment) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.equipoRepository = equipoRepository;
        this.usuarios = usuarios;
        this.equipos = equipos;
        this.prestamos = prestamos;
        this.prestamosMapped = new ArrayList<>();
        mapPrestamos();
        this.threadDumpEndpoint = threadDumpEndpoint;
        this.environment = environment;
    }



    @Override
    public PrestamoDTO findById(int id) {

        PrestamoMapper pm = null;
        for (PrestamoMapper p : prestamosMapped){
            if (p.getId() == id){
                pm = p;
                break;
            }
        }

        if (pm == null) throw new IdPrestamoInvalidoException("tu id no existe");


        return new PrestamoDTO(
                pm.getId(),
                pm.getUsuario().getNombre(),
                pm.getEquipo().getNombre(),
                pm.getDate()
        );
    }


    @Override
    public ArrayList<PrestamoDTO> findAll() {
        return getPrestamosDTO();
    }

    public ArrayList<PrestamoDTO> findPrestamosActivos(){
        return getPrestamosActivosDTO();
    }

    public ArrayList<PrestamoDTO> findByIdUsuario(int idUsuario){
        ArrayList<Integer> usuariosIndex = getUsuariosIndex();

        if (usuariosIndex.contains(idUsuario)){
            return getPrestamosByUsuarioDTO(getPrestamosByUsuario(idUsuario));
        }
        throw new IdUsusarioInvalidoException("El id del usuario es invalido, no existe usuario con ese id");
    }



    @Override
    public Prestamo addPrestamo(Prestamo prestamo) {

        ArrayList<Integer> equiposIndex = getEquiposIndex();
        ArrayList<Integer> usuariosIndex = getUsuariosIndex();

        int indexEquipo = prestamo.getIdEquipo();
        int indexUsuario = prestamo.getIdUsuario();

        if ( !(equiposIndex.contains(indexEquipo)) ){
            throw new IdEquipoInvalidoException("id de equipo invalido");
        } else if ( !(usuariosIndex.contains(indexUsuario)) ) {
            throw new IdUsusarioInvalidoException("id de usuario invalido");
        }


        if (getPrestamosByUsuario(indexUsuario).size() < Integer.parseInt(environment.getProperty("prestamos.limite"))){

            if ( equipoRepository.findById(indexEquipo).getEstado() ){
                equipoRepository.findById(indexEquipo).setEstado(false);
                return repository.addPrestamo(prestamo);
            } else {
                throw new EquipoNoDisponibleException("El equipo que quieres solicitar no esta dispobible");
            }
        }

        throw new LimitePrestamosException("Ya no puedes, regresa algo xd");
    }

    @Override
    public ArrayList<PrestamoDTO> devolverPrestamo(int idUsuario, int idEquipo) {
        ArrayList<Integer> usuarioIndexes = getUsuariosIndex();
        ArrayList<Integer> equipoIndexes = getEquiposIndex();


        // Checar si el usuario si cuenta con el prestamo del id del equipo que quiere devolver
        if (usuarioIndexes.contains(idUsuario) && equipoIndexes.contains(idEquipo)){
            ArrayList<PrestamoMapper> prestamos = getPrestamosByUsuario(idUsuario);

            for (PrestamoMapper pm : prestamos){
                if (pm.getEquipo().getId() == idEquipo){
                    pm.getEquipo().setEstado(true);
                    System.out.println(prestamosMapped.remove(pm));
                    return getPrestamosByUsuarioDTO(prestamos);
                }
            }

            throw new IdPrestamoInvalidoException("Tu usuario no tenia ese prestamo");
        }

        throw new IdUsusarioInvalidoException("Tu usuario o tu equipo son invalidos");
    }

    public void mapPrestamos() {

        prestamosMapped.clear();

        for (Prestamo p : prestamos){
            int idPrestamo = p.getId();
            int idUsuario = p.getIdUsuario();
            int idEquipo = p.getIdEquipo();

            prestamosMapped.add(new PrestamoMapper(idPrestamo,
                    usuarioRepository.findById(idUsuario),
                    equipoRepository.findById(idEquipo),
                    p.getDate()));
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

    private ArrayList<PrestamoDTO> getPrestamosActivosDTO(){
        ArrayList<PrestamoDTO> prestamosDTO = new ArrayList<>();

        for (PrestamoMapper p : prestamosMapped){
            if ( !(p.getEquipo().getEstado()) ) {
                prestamosDTO.add(new PrestamoDTO(
                        p.getId(),
                        p.getUsuario().getNombre(),
                        p.getEquipo().getNombre(),
                        p.getDate()
                ));
            }
        }

        return prestamosDTO;
    }

    public ArrayList<PrestamoDTO> getPrestamosByUsuarioDTO(ArrayList<PrestamoMapper> prestamosMapped){
        ArrayList<PrestamoDTO> prestamosDTO = new ArrayList<>();

        for (PrestamoMapper pm : prestamosMapped){
            prestamosDTO.add(new PrestamoDTO(
                    pm.getId(),
                    pm.getUsuario().getNombre(),
                    pm.getEquipo().getNombre(),
                    pm.getDate()
            ));
        }

        return prestamosDTO;

    }


    public ArrayList<PrestamoMapper> getPrestamosByUsuario(int id){
        ArrayList<PrestamoMapper> prestamosUsuario = new ArrayList<>();

        for (PrestamoMapper pm : prestamosMapped){
            if (pm.getUsuario().getId() == id){
                prestamosUsuario.add(pm);
            }
        }

       // return new ArrayList<>(prestamosMapped.stream().filter(x -> x.getUsuario().getId() == id).toList());


        return prestamosUsuario;
    }



    public ArrayList<Prestamo> getPrestamos(){
        return prestamos;
    }


    private ArrayList<Integer> getEquiposIndex(){
        ArrayList<Integer> indexes = new ArrayList<>();

        for (Equipo e : equipos){
            indexes.add(e.getId());
        }

        return indexes;

    }

    private ArrayList<Integer> getUsuariosIndex(){
        ArrayList<Integer> indexes = new ArrayList<>();

        for (Usuario u : usuarios){
            indexes.add(u.getId());
        }

        return indexes;
    }

    private ArrayList<Integer> getPrestamosIndex(){
        ArrayList<Integer> indexes = new ArrayList<>();

        for (Prestamo p : prestamos){
            indexes.add(p.getId());
        }

        return indexes;
    }




}
