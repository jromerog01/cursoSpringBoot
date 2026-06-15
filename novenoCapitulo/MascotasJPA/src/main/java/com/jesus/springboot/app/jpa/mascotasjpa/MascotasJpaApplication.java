package com.jesus.springboot.app.jpa.mascotasjpa;

import com.jesus.springboot.app.jpa.mascotasjpa.entities.Mascota;
import com.jesus.springboot.app.jpa.mascotasjpa.repositories.MascotaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class MascotasJpaApplication implements CommandLineRunner {

    @Autowired
    private MascotaRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(MascotasJpaApplication.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

//        System.out.println(repository.updateTipo(152, "Gato"))

        System.out.println(repository.ultimoRegistro().get());


//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Ingresa el id de tu mascota");
//        int id = scanner.nextInt();
//
//        deleteMascota(id);

//        List<Object[]> mascotitas = repository.getNombreYRaza();
//
//        List<Mascota> buscada = repository.findByNombreLike("%B%");
//
//
//        for (Object[] o : mascotitas){
//            System.out.println(o[0] + " es un " + o[1]);
//        }
//
//        System.out.println("====== Mascota Buscada =====");
//        buscada.forEach(System.out::println);
//
//
//
//
//        Mascota newMascota = new Mascota("Max", "Tortuga", "Marina", 45);
//        repository.save(newMascota);

    }

    @Transactional
    public void crearMascota(){

        Scanner scanner = new Scanner(System.in);
        String nombre = scanner.next();
        String tipo = scanner.next();
        String raza = scanner.next();
        int anios = Integer.parseInt(scanner.next());

        scanner.close();

        repository.save(new Mascota(nombre, tipo, raza, anios));

        System.out.println("La mascota ha sido creada !! :D");

    }


    @Transactional
    public void actualizarRazaMascota(int idMascota){
        Optional<Mascota> mascota = repository.findById(idMascota);



        if(mascota.isPresent()){
            System.out.println("Tu mascota es: \n" + mascota + "\n");

            System.out.println("Ingresa la nueva raza: ");

            Scanner scanner = new Scanner(System.in);
            String raza = scanner.next();

            mascota.get().setRaza(raza);
            repository.save(mascota.get());
            System.out.println("La raza de " + mascota.get().getNombre() + " ha sido actualizada :D");
            System.out.printf("Sus nuevos datos son: " + mascota);
            return;
        }

        System.out.println("El id de tu mascota no es valido");
    }

    @Transactional
    public void deleteById(int id){
        System.out.println("Esta es tu mascota: " + repository.findById(id));

        System.out.println("Estas seguro que quieres eliminarl@?");
        System.out.println("Si(1) / No(0)");

        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt();

        if (opcion == 1){
            repository.deleteById(id);
            System.out.println("Mascota eliminada correctamente D: ");
            return;
        }

        System.out.println("Abortando mision...");
    }

    @Transactional
    public void deleteMascota(int id){
        Optional<Mascota> mascota = repository.findById(id);

        if(mascota.isPresent()){
            System.out.println("tu mascota es: \n" + mascota);

            System.out.println("Estas seguro que quieres eliminarl@?");
            System.out.println("Si(1) / No(0)");

            Scanner scanner = new Scanner(System.in);
            int opcion = scanner.nextInt();

            if (opcion == 1){
                repository.delete(mascota.get());

                System.out.println("Mascota eliminada correctamente D: ");
                return;
            }
            System.out.println("Abortando mision...");
        }
        System.out.println("El id de tu mascota es invalido");

    }
}
