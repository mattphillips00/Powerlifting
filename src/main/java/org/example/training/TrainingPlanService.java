package org.example.training;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingPlanService {

    private final TrainingPlanRepository trainingPlanRepository;

    public TrainingPlanService(TrainingPlanRepository trainingPlanRepository) {
        this.trainingPlanRepository = trainingPlanRepository;
    }

    public List<TrainingPlan> getAllPlans() {
        return trainingPlanRepository.findAll();
    }

    public TrainingPlan getPlanById(Long id) {
        return trainingPlanRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Training plan not found with id: " + id));
    }

    public TrainingPlan createPlan(TrainingPlan plan) {
        return trainingPlanRepository.save(plan);
    }

    public TrainingPlan updatePlan(Long id, TrainingPlan updatedPlan) {
        var existing = getPlanById(id);
        existing.setName(updatedPlan.getName());
        existing.setDescription(updatedPlan.getDescription());
        existing.setWorkouts(updatedPlan.getWorkouts());
        return trainingPlanRepository.save(existing);
    }

    public void deletePlan(Long id) {
        trainingPlanRepository.deleteById(id);
    }
}

