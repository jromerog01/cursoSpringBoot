package com.jesus.springboot.app.jpa.mascotasjpa.repositories;

import com.jesus.springboot.app.jpa.mascotasjpa.entities.Mascota;
import com.jesus.springboot.app.jpa.mascotasjpa.entities.MascotaDTO;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MascotaRepository extends CrudRepository<Mascota, Integer> {

    List<Mascota> findByTipo(String tipo);

    @Query("select m from Mascota m where m.anios > 3 and m.anios < 9 order by m.anios desc limit 2")
    List<Mascota> buscarTodas();

    @Query("select g from Mascota g where g.tipo=?1 and g.anios<?2")
    List<Mascota> mascotasJovenes(String tipo, int edad);

    @Query("select m.nombre , m.raza from Mascota m")
    List<Object[]> getNombreYRaza();

    @Query("select concat(m,m) from Mascota m where m.nombre = ?1")
    Optional<Mascota> findByNombre(String nombre);

    @Query("select upper(concat(m.nombre, ' ', m.tipo)) from Mascota m")
    List<String> getNombreYTipo();

    @Query("select new Mascota(m.nombre, m.raza) from Mascota m")
    List<Mascota> getNewMascotasNombreRaza();

    @Query("select new com.jesus.springboot.app.jpa.mascotasjpa.entities.MascotaDTO(concat(m.nombre, ' tiene ', m.anios), m.raza) from Mascota m")
    List<MascotaDTO> getMascotasDTO();

    @Query("select count( distinct(m.tipo)) from Mascota m")
    List<String> getTiposDistinct();

    @Modifying
    @Query("update Mascota m set m.tipo = ?2 where m.id = ?1")
    int updateTipo(int id, String tipo);

    @Query("select concat(m.raza,' ', length(m.raza) ) from Mascota m where length(m.raza) = (select max(length(l.raza)) from Mascota l)")
    String getRazaMasLarga();

    @Query("select m from Mascota m where m.id = (select max(m.id) from Mascota m)")
    Optional<Mascota> ultimoRegistro();



}
