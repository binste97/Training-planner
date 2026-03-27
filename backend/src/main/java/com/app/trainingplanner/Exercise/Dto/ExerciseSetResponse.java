package com.app.trainingplanner.Exercise.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ExerciseSetResponse {

    private UUID exerciseId;
    private Double weight;
    private Double reps;

}
