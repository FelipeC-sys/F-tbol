package com.prueba.futbol.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prueba.futbol.entity.Entrenamiento;

public interface EntrenamientoRepository
        extends JpaRepository<Entrenamiento, Long> {

    List<Entrenamiento> findByNumeroEntrenamiento(int numero);
}