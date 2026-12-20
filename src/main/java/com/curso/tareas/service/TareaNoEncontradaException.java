package com.curso.tareas.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Si esta excepción llega a la API, la respuesta es 404 Not Found en vez de un error 500
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TareaNoEncontradaException extends RuntimeException {

    private final Long id;

    public TareaNoEncontradaException(Long id) {
        super("No existe la tarea " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
