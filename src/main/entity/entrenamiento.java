package com.prueba.futbol.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jugador;

    private double potenciaTiro;

    private double velocidad;

    private int pases;

    private double resultado;

    private int numeroEntrenamiento;
}