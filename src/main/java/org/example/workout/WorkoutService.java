package org.example.workout;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public List<Workout> getAllWorkouts() {
        return workoutRepository.findAll();
    }

    public Workout getWorkoutById(Long id) {
        return workoutRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Workout not found with id: " + id));
    }

    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    public Workout updateWorkout(Long id, Workout updatedWorkout) {
        final var existing = getWorkoutById(id);
        existing.setName(updatedWorkout.getName());
        existing.setNotes(updatedWorkout.getNotes());
        existing.setExercises(updatedWorkout.getExercises());
        existing.setCompleted(updatedWorkout.isCompleted());
        existing.setEndTime(updatedWorkout.getEndTime());
        return workoutRepository.save(existing);
    }

    public void deleteWorkout(Long id) {
        workoutRepository.deleteById(id);
    }
}

