package com.app.trainingplanner.Workout.Dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter
public class WorkoutSessionResponse {
    private UUID id;
    private LocalDateTime performedAt;
}

