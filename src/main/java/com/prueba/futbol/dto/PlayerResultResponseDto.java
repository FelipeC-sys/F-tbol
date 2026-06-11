package com.prueba.futbol.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PlayerResultResponseDto {

    private String playerName;
    private Double score;
}