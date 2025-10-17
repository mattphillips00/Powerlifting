package org.example.model.workout;

import org.example.constants.PresetTrainingPlans;
import org.example.constants.TrainingSetType;
import org.example.exercise.Exercise;
import org.example.exercise.ExerciseType;
import org.example.training.TrainingSet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class TrainingPlanTest {
    @Test
    public void shouldCreateATrainingPlanUsingAPreset() {
        final var trainingPlan = PresetTrainingPlans.WENDLER_531_1_WEEK;
        trainingPlan.getWorkouts().getLast().addExercise(new Exercise(ExerciseType.BENCH_PRESS, List.of(
            new TrainingSet(20.0, 10, 20, TrainingSetType.WARM_UP),
            new TrainingSet(40.0, 6, 40, TrainingSetType.WARM_UP),
            new TrainingSet(60.0, 4, 60),
            new TrainingSet(80.0, 3, 80),
            new TrainingSet(100.0, 1, 100, TrainingSetType.MAX_EFFORT)
        )));
        assertThat(trainingPlan.getWorkouts().getLast().getExercises().size()).isEqualTo(2);
        assertThat(trainingPlan.getWorkouts().getLast().calculateTotalWeight()).isEqualTo(300.0);
        assertThat(trainingPlan.getWorkouts().getLast().calculateTotalVolume()).isEqualTo(1020.0);
    }
}
