package com.jesus.springboot.app.prestamos.prestamosequipocomputo;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.EquipoRepository;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.ImplUsuarioRepositoryJson;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.ImplEquipoRepositoryJson;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.annotation.SessionScope;

@Configuration
public class AppConfig {

    @Bean
    @SessionScope
    public UsuarioRepository getUsuarios(){
        return new ImplUsuarioRepositoryJson();
    }

    @Bean
    @SessionScope
    public EquipoRepository getEquipos(){
        return new ImplEquipoRepositoryJson();
    }



}
