package org.example.training;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/training-plans")
public class TrainingPlanController {

    private final TrainingPlanService trainingPlanService;

    public TrainingPlanController(TrainingPlanService trainingPlanService) {
        this.trainingPlanService = trainingPlanService;
    }

    @GetMapping
    public List<TrainingPlan> getAllPlans() {
        return trainingPlanService.getAllPlans();
    }

    @GetMapping("/{id}")
    public TrainingPlan getPlan(@PathVariable Long id) {
        return trainingPlanService.getPlanById(id);
    }

    @PostMapping
    public TrainingPlan createPlan(@RequestBody TrainingPlan plan) {
        return trainingPlanService.createPlan(plan);
    }

    @PutMapping("/{id}")
    public TrainingPlan updatePlan(@PathVariable Long id, @RequestBody TrainingPlan plan) {
        return trainingPlanService.updatePlan(id, plan);
    }

    @DeleteMapping("/{id}")
    public void deletePlan(@PathVariable Long id) {
        trainingPlanService.deletePlan(id);
    }
}

