package com.app.trainingplanner.Exercise.Repository;

import com.app.trainingplanner.Exercise.Entity.ExerciseSet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExerciseSetRepository extends JpaRepository<ExerciseSet, UUID> {

};
