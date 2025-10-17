package org.example.user;

import jakarta.persistence.*;
import org.example.workout.Workout;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class PerformanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "performance_log_id")
    private List<Workout> workouts = new ArrayList<>();

    protected PerformanceLog() {}

    public PerformanceLog(List<Workout> workouts) {
        this.workouts = new ArrayList<>(workouts);
    }

    public void addWorkout(Workout workout) {
        workouts.add(workout);
    }

    public void removeWorkout(Workout workout) {
        workouts.remove(workout);
    }

    public int computeTotalWorkouts() {
        return workouts.size();
    }

    public LocalDate fetchFirstWorkout() {
        return workouts.getFirst().getDate();
    }

    public LocalDate fetchMostRecentWorkout() {
        return workouts.getLast().getDate();
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

}
