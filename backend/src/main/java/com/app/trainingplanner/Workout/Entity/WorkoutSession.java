package com.app.trainingplanner.Workout.Entity;

import com.app.trainingplanner.Exercise.Entity.ExercisePerformed;
import com.app.trainingplanner.User.Entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class WorkoutSession {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private LocalDateTime performedAt;

    @ManyToOne(optional = false)
    private User user;

    @OneToMany(mappedBy = "workoutSession",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<ExercisePerformed> exercises = new ArrayList<>();
}

