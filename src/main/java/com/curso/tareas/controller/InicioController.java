package com.curso.tareas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Un controller de ejemplo: responde cuando entrás a http://localhost:8080
@RestController
public class InicioController {

    @GetMapping("/")
    public String inicio() {
        return "¡La API del gestor de tareas está funcionando! Probala en /swagger-ui.html";
    }
}
