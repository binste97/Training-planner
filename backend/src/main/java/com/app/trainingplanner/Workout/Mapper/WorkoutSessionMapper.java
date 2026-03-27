package com.app.trainingplanner.Workout.Mapper;

import com.app.trainingplanner.Workout.Dto.WorkoutSessionResponse;
import com.app.trainingplanner.Workout.Entity.WorkoutSession;
import org.springframework.stereotype.Component;

@Component
public class WorkoutSessionMapper {

    public WorkoutSessionResponse toResponse(WorkoutSession entity) {
        WorkoutSessionResponse dto = new WorkoutSessionResponse();
        dto.setId(entity.getId());
        dto.setPerformedAt(entity.getPerformedAt());
        return dto;
    }
}

