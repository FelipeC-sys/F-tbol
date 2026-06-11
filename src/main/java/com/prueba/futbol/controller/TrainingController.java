package com.prueba.futbol.controller;

import com.prueba.futbol.dto.TrainingRequestDto;
import com.prueba.futbol.service.TrainingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trainings")
public class TrainingController {

    private final TrainingService service;

    public TrainingController(TrainingService service) {
        this.service = service;
    }

    @PostMapping
    public Object saveTraining(
            @RequestBody TrainingRequestDto request) {

        return service.saveTraining(request);
    }

    @GetMapping("/starters")
    public Object getStarters() {

        return service.getStarterTeam();
    }
}