package com.prueba.futbol.dto;

import lombok.Data;
import java.util.List;

@Data
public class TrainingRequestDto {

    private Integer trainingNumber;
    private List<PlayerTrainingRequestDto> players;
}