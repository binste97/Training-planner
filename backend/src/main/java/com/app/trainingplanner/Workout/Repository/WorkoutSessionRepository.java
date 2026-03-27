package com.app.trainingplanner.Workout.Repository;

import com.app.trainingplanner.Workout.Entity.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, UUID> {

}
