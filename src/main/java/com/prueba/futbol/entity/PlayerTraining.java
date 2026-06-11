package com.prueba.futbol.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player_training")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerTraining {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer trainingNumber;

    private String playerName;

    private Double shotPower;

    private Double speed;

    private Integer passes;

    private Double result;
}