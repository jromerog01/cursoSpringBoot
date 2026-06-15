package com.jesus.springboot.di.app.proyectocursocuartocapitulo.models;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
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
    private ArrayList<Item> items;

    public Invoice(){

    }

    @PostConstruct
    public void changeList(){
        ArrayList<Item> nueva = new ArrayList<>();
        nueva.add(new Item(new Product("Platillas", 333), 13));

        this.items = nueva;
    }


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

    public ArrayList<Item> getItems() {
        return items;
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public int getTotalFinal(){
        int totalFinal = 0;

        for (Item x : items){
            totalFinal += x.getTotal();
        }
        return totalFinal;
    }



}
