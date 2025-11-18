package com.example.fitnesstracker.models;

import java.io.Serializable;

public class WorkoutSession implements Serializable {
    private String workoutName;
    private int durationMinutes;
    private int reps;
    private int caloriesBurned;
    private long timestamp;
    
    public WorkoutSession(String workoutName, int durationMinutes, int reps) {
        this.workoutName = workoutName;
        this.durationMinutes = durationMinutes;
        this.reps = reps;
        this.timestamp = System.currentTimeMillis();
        this.caloriesBurned = calculateCalories();
    }
    
    private int calculateCalories() {
        // Simple calorie calculation: 5 calories per minute + 0.5 per rep
        return (durationMinutes * 5) + (int)(reps * 0.5);
    }
    
    public String getWorkoutName() { return workoutName; }
    public int getDurationMinutes() { return durationMinutes; }
    public int getReps() { return reps; }
    public int getCaloriesBurned() { return caloriesBurned; }
    public long getTimestamp() { return timestamp; }
}