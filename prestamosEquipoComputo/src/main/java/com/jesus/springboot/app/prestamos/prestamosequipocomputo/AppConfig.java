package com.jesus.springboot.app.prestamos.prestamosequipocomputo;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Usuario;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;

@Configuration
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
        return new ImplPrestamoRepository();
    }


    @Bean
    @SessionScope
    public ArrayList<Usuario> getUsuarios(){
        return getUsuarioRepository().findAll();
    }


}
