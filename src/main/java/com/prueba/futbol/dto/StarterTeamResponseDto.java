package com.prueba.futbol.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class StarterTeamResponseDto {

    private List<PlayerResultResponseDto> starters;
}