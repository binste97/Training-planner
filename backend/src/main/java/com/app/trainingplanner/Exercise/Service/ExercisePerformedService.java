package com.app.trainingplanner.Exercise.Service;

import com.app.trainingplanner.Exercise.Entity.ExercisePerformed;
import com.app.trainingplanner.Exercise.Repository.ExercisePerformedRepository;
import com.app.trainingplanner.Workout.Entity.WorkoutSession;
import com.app.trainingplanner.Workout.Repository.WorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExercisePerformedService {

    private final ExercisePerformedRepository exercisePerformedRepository;
    private final WorkoutSessionRepository workoutSessionRepository;

    public ExercisePerformed addExerciseToWorkout(UUID workoutId, String exerciseName) {

        WorkoutSession workout = workoutSessionRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        ExercisePerformed exercise = new ExercisePerformed();
        exercise.setWorkoutSession(workout);
        exercise.setExerciseName(exerciseName);

        return exercisePerformedRepository.save(exercise);
    }
}
