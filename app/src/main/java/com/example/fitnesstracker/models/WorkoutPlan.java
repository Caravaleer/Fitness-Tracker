package com.example.fitnesstracker.models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WorkoutPlan {
    private String name;
    private String description;
    private List<Exercise> exercises;
    
    public WorkoutPlan(String name, String description, List<Exercise> exercises) {
        this.name = name;
        this.description = description;
        this.exercises = exercises;
    }
    
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<Exercise> getExercises() { return exercises; }
    
    public static class Exercise {
        private String name;
        private int sets;
        private int reps;
        
        public Exercise(String name, int sets, int reps) {
            this.name = name;
            this.sets = sets;
            this.reps = reps;
        }
        
        public String getName() { return name; }
        public int getSets() { return sets; }
        public int getReps() { return reps; }
    }
    
    public static List<WorkoutPlan> getDefaultPlans() {
        List<WorkoutPlan> plans = new ArrayList<>();
        
        plans.add(new WorkoutPlan(
            "Beginner Full Body",
            "Perfect for beginners starting their fitness journey",
            Arrays.asList(
                new Exercise("Push-ups", 3, 10),
                new Exercise("Squats", 3, 15),
                new Exercise("Plank", 3, 30),
                new Exercise("Lunges", 3, 10)
            )
        ));
        
        plans.add(new WorkoutPlan(
            "Upper Body Strength",
            "Focus on building upper body muscles",
            Arrays.asList(
                new Exercise("Push-ups", 4, 15),
                new Exercise("Pull-ups", 3, 8),
                new Exercise("Dips", 3, 12),
                new Exercise("Pike Push-ups", 3, 10)
            )
        ));
        
        plans.add(new WorkoutPlan(
            "Core Blast",
            "Intense core workout for abs and stability",
            Arrays.asList(
                new Exercise("Crunches", 4, 20),
                new Exercise("Russian Twists", 3, 30),
                new Exercise("Leg Raises", 3, 15),
                new Exercise("Mountain Climbers", 4, 20)
            )
        ));
        
        plans.add(new WorkoutPlan(
            "Cardio HIIT",
            "High intensity interval training",
            Arrays.asList(
                new Exercise("Burpees", 4, 10),
                new Exercise("Jump Squats", 4, 15),
                new Exercise("High Knees", 4, 30),
                new Exercise("Jump Rope", 4, 60)
            )
        ));
        
        return plans;
    }
}