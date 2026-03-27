package com.app.trainingplanner.Exercise.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ExerciseSet {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID exercisePerformedId;
    private Double Weight;
    private Double Reps;

    @ManyToOne (optional = false)
    private ExercisePerformed exercise;

}
