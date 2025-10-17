package org.example.exercise;

import org.example.constants.MuscleGroup;
import org.example.constants.ResistanceType;

import java.util.List;

import static java.util.List.of;
import static org.example.constants.MuscleGroup.*;
import static org.example.constants.ResistanceType.BARBELL;

public enum ExerciseType {
    BENCH_PRESS(
        "Bench Press",
        "Press the bar from your chest to full extension",
        of(CHEST),
        of(TRICEPS, SHOULDERS),
    BARBELL
    ),
    SQUAT(
        "Squat",
        "Lower yourself until your hips are below parallel, then drive up",
        of(QUADS, GLUTES, HAMSTRINGS),
        of(CORE),
    BARBELL
    ),
    DEADLIFT(
        "Deadlift",
            "Lift the barbell from the floor to hip height with a flat back",
        of(BACK, GLUTES, HAMSTRINGS),
        of(FULL_BODY, BICEPS, FOREARMS, CORE, QUADS),
    BARBELL
    );

    private final String name;
    private final String description;
    private final List<MuscleGroup> primaryMuscles;
    private final List<MuscleGroup> secondaryMuscles;
    private final ResistanceType resistanceType;

    ExerciseType(String name, String description, List<MuscleGroup> primaryMuscleGroups,
                 List<MuscleGroup> secondaryMuscleGroups, ResistanceType resistanceType) {
        this.name = name;
        this.description = description;
        this.primaryMuscles = primaryMuscleGroups;
        this.secondaryMuscles = secondaryMuscleGroups;
        this.resistanceType = resistanceType;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<MuscleGroup> getPrimaryMuscles() { return primaryMuscles; }
    public List<MuscleGroup> getSecondaryMuscles() { return secondaryMuscles; }
    public ResistanceType getResistanceType() { return resistanceType; }
}
