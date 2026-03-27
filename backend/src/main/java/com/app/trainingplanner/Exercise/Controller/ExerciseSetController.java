package com.app.trainingplanner.Exercise.Controller;

import com.app.trainingplanner.Exercise.Dto.CreateExerciseSetRequest;
import com.app.trainingplanner.Exercise.Dto.ExerciseSetResponse;
import com.app.trainingplanner.Exercise.Entity.ExerciseSet;
import com.app.trainingplanner.Exercise.Mapper.ExerciseSetMapper;
import com.app.trainingplanner.Exercise.Service.ExerciseSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/exercises/{exerciseID}/set")
@RequiredArgsConstructor
public class ExerciseSetController {

    private final ExerciseSetService exerciseSetService;
    private final ExerciseSetMapper exerciseSetMapper;

    @PostMapping
    public ExerciseSetResponse addExerciseSet
            (@PathVariable UUID exerciseID,
             @RequestBody CreateExerciseSetRequest request) {

        request.setExercisePerformedId(exerciseID);
        ExerciseSet saved = exerciseSetService.createExerciseSet(request);

        return exerciseSetMapper.toResponse(saved);
    }

}
