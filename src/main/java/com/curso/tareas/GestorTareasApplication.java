package com.curso.tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Reemplaza al Main de la charla 1: al darle play, Spring Boot levanta un servidor web en http://localhost:8080
@SpringBootApplication
public class GestorTareasApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestorTareasApplication.class, args);
    }
}
