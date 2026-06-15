package com.jesus.springboot.di.app.proyectocursocuartocapitulo;


import com.jesus.springboot.di.app.proyectocursocuartocapitulo.models.Item;
import com.jesus.springboot.di.app.proyectocursocuartocapitulo.models.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Configuration
@PropertySource("classpath:/data.properties")
public class AppConfig {

    @Bean("comprasNavidad")
    public ArrayList<Item> getList(){
        ArrayList<Item> list = new ArrayList<>();

        list.add(new Item(new Product("iPhone 15", 15000), 5));
        list.add(new Item(new Product("AppleWatch SE", 5700), 2));
        list.add(new Item(new Product("Asus Zenbook 14", 16000), 7));

        return list;
    }


    @Bean("comprasRopa")
    public ArrayList<Item> getList2(){
        ArrayList<Item> list = new ArrayList<>();

        list.add(new Item(new Product("Chamarra Levis", 1500), 3));
        list.add(new Item(new Product("Calzones Calvin Klein", 999), 2));
        list.add(new Item(new Product("Playera Guess", 599), 2));
        list.add(new Item(new Product("Tenis Adidas", 1600), 1));

        return list;
    }


}
