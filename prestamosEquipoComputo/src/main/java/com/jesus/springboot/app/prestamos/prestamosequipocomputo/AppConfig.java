package com.jesus.springboot.app.prestamos.prestamosequipocomputo;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;

@Configuration
@PropertySource("classpath:/api.properties")
public class AppConfig {

    @Bean
    @SessionScope
    public UsuarioRepository getUsuarioRepository(){
        return new ImplUsuarioRepositoryJson();
    }

    @Bean
    @SessionScope
    public EquipoRepository getEquipoRepository(){
        return new ImplEquipoRepositoryJson();
    }

    @Bean
    @SessionScope
    public PrestamoRepository getPrestamoRepository(){
        return new ImplPrestamoRepositoryJson();
    }


    @Bean
    @SessionScope
    public ArrayList<Usuario> getUsuarios(){
        return getUsuarioRepository().findAll();
    }


    @Bean
    @SessionScope
    public ArrayList<Equipo> getEquipos(){
        return getEquipoRepository().findAll();
    }

    @Bean
    @SessionScope
    public ArrayList<Prestamo> getPrestamos(){
        return getPrestamoRepository().findAll();
    }


}
