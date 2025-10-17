package org.example.training;

import jakarta.persistence.*;
import org.example.workout.Workout;

import java.util.ArrayList;
import java.util.List;

@Entity
public class TrainingPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "training_plan_id")
    private List<Workout> workouts = new ArrayList<>();

    private String name;
    private String description;

    protected TrainingPlan() {}

    public TrainingPlan(String name, String description, List<Workout> workouts) {
        this.name = name;
        this.description = description;
        this.workouts = new ArrayList<>(workouts);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

    public void setWorkouts(List<Workout> workouts) {
        this.workouts = workouts;
    }
}
