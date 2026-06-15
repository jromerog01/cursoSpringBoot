package com.jesus.springboot.app.cafeteria.repaso_deportes.aspects;

import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepository;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepository;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Order(2)
@Component
public class CargarPersonasAspect {

    @Autowired
    private PersonaRepository personaRepository;


    // Metodos de Persona
    @Pointcut("within(com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepositoryJsonImpl)")
    public void todosLosMetodosPersona(){}

    @Pointcut("execution(* com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepositoryJsonImpl.findAll(..))")
    public void findAllPersona(){}

    @Before(" todosLosMetodosPersona() && !findAllPersona() ")
    public void cargarPersonasPersona(){
        personaRepository.findAll();
    }


    // Metodos de Deporte
    @Pointcut("within(com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepositoryJsonImpl)")
    public void todosLosMetodosDeporte(){}

    @Pointcut("execution(* com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepositoryJsonImpl.findAll(..))")
    public void findAllDeporte(){}

    @Before(" todosLosMetodosDeporte() && !findAllDeporte() ")
    public void cargarPersonas (){
        personaRepository.findAll();
    }

}
