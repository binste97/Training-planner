package com.app.trainingplanner.Exercise.Mapper;

import com.app.trainingplanner.Exercise.Dto.ExerciseSetResponse;
import com.app.trainingplanner.Exercise.Entity.ExerciseSet;
import org.springframework.stereotype.Component;

@Component
public class ExerciseSetMapper {


    public ExerciseSetResponse toResponse(ExerciseSet dto) {

        ExerciseSetResponse set = new ExerciseSetResponse();
        set.setReps(dto.getReps());
        set.setWeight(dto.getWeight());
        return set;
    }
}

