package com.app.trainingplanner.Exercise.Controller;

import com.app.trainingplanner.Exercise.Repository.ExercisePerformedRepository;
import com.app.trainingplanner.Exercise.Service.ExerciseSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exerciseSetPerformed")
@RequiredArgsConstructor
public class ExercisePerformedController {

    private final ExerciseSetService exerciseSetService;
    private final ExercisePerformedRepository exercisePerformedRepository;

}
