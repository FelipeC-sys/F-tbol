package com.prueba.futbol.service;

import com.prueba.futbol.dto.*;
import com.prueba.futbol.entity.PlayerTraining;
import com.prueba.futbol.repository.PlayerTrainingRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TrainingService {

    private final PlayerTrainingRepository repository;

    public TrainingService(PlayerTrainingRepository repository) {
        this.repository = repository;
    }

    public MessageResponseDto saveTraining(TrainingRequestDto request) {

        for (PlayerTrainingRequestDto player : request.getPlayers()) {

            double score =
                    (player.getShotPower() * 0.20) +
                    (player.getSpeed() * 0.30) +
                    (player.getPasses() * 0.50);

            PlayerTraining training = new PlayerTraining();

            training.setTrainingNumber(request.getTrainingNumber());
            training.setPlayerName(player.getPlayerName());
            training.setShotPower(player.getShotPower());
            training.setSpeed(player.getSpeed());
            training.setPasses(player.getPasses());
            training.setResult(score);

            repository.save(training);
        }

        return new MessageResponseDto(
                "Entrenamiento almacenado correctamente");
    }

    public Object getStarterTeam() {

        List<PlayerTraining> trainings = repository.findAll();

        long totalTrainings =
                trainings.stream()
                        .map(PlayerTraining::getTrainingNumber)
                        .distinct()
                        .count();

        if (totalTrainings < 3) {

            return new MessageResponseDto(
                    "No hay suficiente información");
        }

        Map<String, Double> averages =
                trainings.stream()
                        .collect(Collectors.groupingBy(
                                PlayerTraining::getPlayerName,
                                Collectors.averagingDouble(
                                        PlayerTraining::getResult)));

        List<PlayerResultResponseDto> starters =
                averages.entrySet()
                        .stream()
                        .sorted(Map.Entry.<String, Double>comparingByValue()
                                .reversed())
                        .limit(5)
                        .map(e -> new PlayerResultResponseDto(
                                e.getKey(),
                                e.getValue()))
                        .toList();

        return new StarterTeamResponseDto(starters);
    }
}