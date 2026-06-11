package com.prueba.futbol.repository;

import com.prueba.futbol.entity.PlayerTraining;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerTrainingRepository
        extends JpaRepository<PlayerTraining, Long> {
}