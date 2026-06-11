package com.prueba.futbol.dto;

import lombok.Data;

@Data
public class PlayerTrainingRequestDto {

    private String playerName;
    private Double shotPower;
    private Double speed;
    private Integer passes;
}