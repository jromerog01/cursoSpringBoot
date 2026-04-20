package com.jesus.springboot.di.app.proyectocursocuartocapitulo.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class Invoice {

    @Autowired
    private Client client;

    @Value("${invoice.description.ropa}")
    private String description;

    @Autowired
    @Qualifier("comprasRopa")
    private ArrayList<Item> list;

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<Item> getList() {
        return list;
    }

    public void setList(ArrayList<Item> list) {
        this.list = list;
    }

    public int getFinal(){
        int suma = 0;

        for (Item x : list){
            suma += x.getTotal();
        }

        return suma;
    }
}
