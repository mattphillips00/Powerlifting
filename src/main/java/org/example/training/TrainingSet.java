package org.example.training;

import jakarta.persistence.*;
import org.example.constants.TrainingSetType;
import org.example.exercise.Exercise;

import static org.example.constants.TrainingSetType.WORKING;

@Entity
public class TrainingSet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercise_id")
    private Exercise exercise;

    private Double weight;
    private int reps;
    private int percentageOf1RM;
    private Integer rpe;
    private TrainingSetType type;

    public TrainingSet() {}

    public TrainingSet(Double weight, int reps, int percentageOf1RM) {
        this.weight = weight;
        this.reps = reps;
        this.percentageOf1RM = percentageOf1RM;
        this.type = WORKING;
    }

    public TrainingSet(Double weight, int reps, int percentageOf1RM, TrainingSetType type) {
        this.weight = weight;
        this.reps = reps;
        this.percentageOf1RM = percentageOf1RM;
        this.type = type;
    }

    public TrainingSet(int reps, int percentageOf1RM) {
        this.reps = reps;
        this.percentageOf1RM = percentageOf1RM;
        this.type = WORKING;
    }

    public TrainingSet(int reps, int percentageOf1RM, TrainingSetType type) {
        this.reps = reps;
        this.percentageOf1RM = percentageOf1RM;
        this.type = type;
    }

    public Double calculateVolume() {
        return weight * reps;
    }

    public Double getWeight() {
        return weight;
    }

    public int getReps() {
        return reps;
    }

    public int getPercentageOf1RM() {
        return percentageOf1RM;
    }

    public Integer getRpe() {
        return rpe;
    }

    public void setRpe(Integer rpe) {
        this.rpe = rpe;
    }

    public TrainingSetType getType() {
        return type;
    }

    public void setType(TrainingSetType type) {
        this.type = type;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}
