package com.app.trainingplanner.Exercise.Repository;

import com.app.trainingplanner.Exercise.Entity.ExercisePerformed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExercisePerformedRepository extends JpaRepository<ExercisePerformed, UUID> {

}
