package com.prueba.futbol.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.prueba.futbol.dto.EntrenamientoDTO;
import com.prueba.futbol.entity.Entrenamiento;
import com.prueba.futbol.repository.EntrenamientoRepository;

@Service
public class EntrenamientoService {

    private final EntrenamientoRepository repository;

    public EntrenamientoService(EntrenamientoRepository repository) {
        this.repository = repository;
    }

    public Entrenamiento guardar(EntrenamientoDTO dto) {

        double resultado =
                dto.getPotenciaTiro() * 0.20 +
                dto.getVelocidad() * 0.30 +
                dto.getPases() * 0.50;

        Entrenamiento e = new Entrenamiento();

        e.setJugador(dto.getJugador());
        e.setPotenciaTiro(dto.getPotenciaTiro());
        e.setVelocidad(dto.getVelocidad());
        e.setPases(dto.getPases());
        e.setNumeroEntrenamiento(dto.getNumeroEntrenamiento());
        e.setResultado(resultado);

        return repository.save(e);
    }

    public Object obtenerTitulares() {

        List<Entrenamiento> lista = repository.findAll();

        long entrenamientos =
                lista.stream()
                        .map(Entrenamiento::getNumeroEntrenamiento)
                        .distinct()
                        .count();

        if (entrenamientos < 3) {
            return Map.of(
                    "mensaje",
                    "No hay suficiente información");
        }

        Map<String, Double> promedio =
                lista.stream()
                        .collect(Collectors.groupingBy(
                                Entrenamiento::getJugador,
                                Collectors.averagingDouble(
                                        Entrenamiento::getResultado)));

        return promedio.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue()
                        .reversed())
                .limit(5)
                .collect(Collectors.toList());
    }
}