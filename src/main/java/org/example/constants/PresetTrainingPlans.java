package org.example.constants;

import org.example.exercise.Exercise;
import org.example.training.TrainingPlan;
import org.example.training.TrainingSet;
import org.example.workout.Workout;

import static java.util.List.of;
import static org.example.constants.TrainingSetType.AMRAP;
import static org.example.constants.TrainingSetType.WARM_UP;
import static org.example.exercise.ExerciseType.*;

public final class PresetTrainingPlans {

    private PresetTrainingPlans() {
    }

    public static final TrainingPlan WENDLER_531_1_WEEK = new TrainingPlan(
        "Wendler's 5/3/1",
        "A classic strength program using percentage-based progression and BBB accessory work.",
        of(
            new Workout("Day 1 - Push", "", of(
                new Exercise(BENCH_PRESS, of(
                    new TrainingSet(10, 20, WARM_UP),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 75),
                    new TrainingSet(5, 85, AMRAP),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55)
                ))
            )),
            new Workout("Day 2 - Pull", "", of(
                new Exercise(DEADLIFT, of(
                    new TrainingSet(10, 20, WARM_UP),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 75),
                    new TrainingSet(5, 85, AMRAP),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55)
                ))
            )),
            new Workout("Day 3 - Legs", "", of(
                new Exercise(SQUAT, of(
                    new TrainingSet(10, 20, WARM_UP),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 65),
                    new TrainingSet(5, 75),
                    new TrainingSet(5, 85, AMRAP),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55),
                    new TrainingSet(10, 55)
                ))
            ))
        )
    );
}
