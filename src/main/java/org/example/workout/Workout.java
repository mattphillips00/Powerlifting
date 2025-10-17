package org.example.workout;

import jakarta.persistence.*;
import org.example.exercise.Exercise;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static java.time.Duration.between;
import static java.time.LocalDateTime.now;

@Entity
public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Exercise> exercises = new ArrayList<>();

    private String name;
    private String notes;
    private LocalDate date;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean completed;

    protected Workout() {}

    public Workout(String name, String notes) {
        this.name = name;
        this.notes = notes;
        this.date = LocalDate.now();
        this.startTime = now();
        this.exercises = new ArrayList<>();
    }

    public Workout(String name, String notes, List<Exercise> exercises) {
        this.name = name;
        this.notes = notes;
        this.date = LocalDate.now();
        this.startTime = now();
        this.exercises = new ArrayList<>(exercises);
    }

    public void addExercise(Exercise exercise) {
        this.exercises.add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        this.exercises.remove(exercise);
    }

    public double calculateTotalVolume() {
        return exercises.stream()
            .filter(Objects::nonNull)
            .mapToDouble(Exercise::calculateTotalVolume)
            .sum();
    }

    public double calculateTotalWeight() {
        return exercises.stream()
            .filter(Objects::nonNull)
            .mapToDouble(Exercise::calculateTotalWeight)
            .sum();
    }

    public Duration calculateDuration() {
        return between(startTime, completed ? endTime : now());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises.clear();
        if (exercises != null) {
            exercises.forEach(exercise -> exercise.setWorkout(this));
            this.exercises.addAll(exercises);
        }
    }
}
