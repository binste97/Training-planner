package com.app.trainingplanner.Workout.Service;

import com.app.trainingplanner.User.Repository.UserRepository;
import com.app.trainingplanner.Workout.Entity.WorkoutSession;
import com.app.trainingplanner.Workout.Repository.WorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkoutSessionService {

    private final WorkoutSessionRepository workoutSessionRepository;
    private final UserRepository userRepository;

    public WorkoutSession createWorkout(UUID userId) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        WorkoutSession workout = new WorkoutSession();
        workout.setUser(user);
        workout.setPerformedAt(LocalDateTime.now());

        return workoutSessionRepository.save(workout);
    }

    public WorkoutSession getWorkout(UUID workoutId) {
        return workoutSessionRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));
    }

    public List<WorkoutSession> getWorkoutsForUser(UUID userId) {
        return workoutSessionRepository.findAll()
                .stream()
                .filter(w -> w.getUser().getId().equals(userId))
                .toList();
    }
}
