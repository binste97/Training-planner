package com.app.trainingplanner.Exercise.Service;

import com.app.trainingplanner.Exercise.Dto.CreateExerciseSetRequest;
import com.app.trainingplanner.Exercise.Entity.ExercisePerformed;
import com.app.trainingplanner.Exercise.Entity.ExerciseSet;
import com.app.trainingplanner.Exercise.Repository.ExercisePerformedRepository;
import com.app.trainingplanner.Exercise.Repository.ExerciseSetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExerciseSetService {

    private final ExerciseSetRepository exerciseSetRepository;
    private final ExercisePerformedRepository exercisePerformedRepository;

    public ExerciseSet createExerciseSet(CreateExerciseSetRequest request) {

        ExercisePerformed parent = exercisePerformedRepository.
                findById(request.getExercisePerformedId()).orElseThrow();

        ExerciseSet set = new ExerciseSet();
        set.setExercise(parent);
        set.setReps(request.getReps());
        set.setWeight(request.getWeight());

        return exerciseSetRepository.save(set);
    }
}
