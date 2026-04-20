package com.jesus.springboot.di.app.proyectocursocuartocapitulo.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component

public class Client {

    @Value("${fix.name}")
    private String name;

    @Value("${fix.lastname}")
    private String lastname;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}
