package org.example.exercise;

class ExerciseSuggestion {
    private final ExerciseType recommendedExercise;
    private final String explanation;

    public ExerciseSuggestion(ExerciseType recommendedExercise, String explanation) {
        this.recommendedExercise = recommendedExercise;
        this.explanation = explanation;
    }

    public ExerciseType getRecommendedExercise() {
        return recommendedExercise;
    }

    public String getExplanation() {
        return explanation;
    }
}

