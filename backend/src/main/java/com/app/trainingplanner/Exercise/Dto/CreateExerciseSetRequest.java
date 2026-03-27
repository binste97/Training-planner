package com.app.trainingplanner.Exercise.Dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class CreateExerciseSetRequest {

    private Double weight;
    private Double reps;
    @NotBlank
    private UUID exercisePerformedId;

}
