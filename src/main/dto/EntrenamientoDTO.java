package com.prueba.futbol.dto;

import lombok.Data;

@Data
public class EntrenamientoDTO {

    private String jugador;

    private double potenciaTiro;

    private double velocidad;

    private int pases;

    private int numeroEntrenamiento;
}