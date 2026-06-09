package com.prueba.futbol.controller;

import org.springframework.web.bind.annotation.*;

import com.prueba.futbol.dto.EntrenamientoDTO;
import com.prueba.futbol.service.EntrenamientoService;

@RestController
@RequestMapping("/api")
public class EntrenamientoController {

    private final EntrenamientoService service;

    public EntrenamientoController(
            EntrenamientoService service) {

        this.service = service;
    }

    @PostMapping("/entrenamientos")
    public Object guardar(
            @RequestBody EntrenamientoDTO dto) {

        return service.guardar(dto);
    }

    @GetMapping("/titulares")
    public Object titulares() {

        return service.obtenerTitulares();
    }
}