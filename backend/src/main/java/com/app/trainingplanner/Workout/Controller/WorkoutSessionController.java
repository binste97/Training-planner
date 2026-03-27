package com.app.trainingplanner.Workout.Controller;

import com.app.trainingplanner.Workout.Dto.WorkoutSessionResponse;
import com.app.trainingplanner.Workout.Mapper.WorkoutSessionMapper;
import com.app.trainingplanner.Workout.Service.WorkoutSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users/{userId}/workouts")
@RequiredArgsConstructor
public class WorkoutSessionController {

    private final WorkoutSessionService workoutSessionService;
    private final WorkoutSessionMapper workoutSessionMapper;

    @PostMapping
    public WorkoutSessionResponse createWorkout(@PathVariable UUID userId) {
        var workout = workoutSessionService.createWorkout(userId);
        return workoutSessionMapper.toResponse(workout);
    }

    @GetMapping
    public List<WorkoutSessionResponse> getWorkouts(@PathVariable UUID userId) {
        return workoutSessionService.getWorkoutsForUser(userId)
                .stream().map(workoutSessionMapper::toResponse)
                .toList();
    }

    @GetMapping("/{workoutId}")
    public WorkoutSessionResponse getWorkout(@PathVariable UUID workoutId) {
        var workout = workoutSessionService.getWorkout(workoutId);
        return workoutSessionMapper.toResponse(workout);
    }
}
