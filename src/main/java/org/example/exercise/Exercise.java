package org.example.exercise;

import jakarta.persistence.*;
import org.example.training.TrainingSet;
import org.example.workout.Workout;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "workout_id")
    private Workout workout;

    @Enumerated(EnumType.STRING)
    private ExerciseType exerciseType;

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrainingSet> trainingSets;

    protected Exercise() {}

    public Exercise(ExerciseType exerciseType, List<TrainingSet> trainingSets) {
        this.exerciseType = exerciseType;
        setTrainingSets(trainingSets);
    }

    public double calculateTotalVolume() {
        return trainingSets.stream()
            .filter(Objects::nonNull)
            .filter(trainingSet -> trainingSet.getWeight() != null)
            .mapToDouble(TrainingSet::calculateVolume)
            .sum();
    }

    public double calculateTotalWeight() {
        return trainingSets.stream()
            .filter(Objects::nonNull)
            .filter(trainingSet -> trainingSet.getWeight() != null)
            .mapToDouble(TrainingSet::getWeight)
            .sum();
    }

    public void setWorkout(Workout workout) {
        this.workout = workout;
    }

    public ExerciseType getExerciseType() {
        return exerciseType;
    }

    public Exercise setExerciseType(ExerciseType exerciseType) {
        this.exerciseType = exerciseType;
        return this;
    }

    public List<TrainingSet> getTrainingSets() {
        return trainingSets;
    }

    public void setTrainingSets(List<TrainingSet> trainingSets) {
        this.trainingSets = new ArrayList<>();
        if (trainingSets != null) {
            trainingSets.forEach(this::addTrainingSet);
        }
    }

    public void addTrainingSet(TrainingSet trainingSet) {
        trainingSets.add(trainingSet);
        trainingSet.setExercise(this);
    }

    public void removeTrainingSet(TrainingSet trainingSet) {
        trainingSets.remove(trainingSet);
        trainingSet.setExercise(null);
    }
}
