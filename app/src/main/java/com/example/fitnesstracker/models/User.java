package com.example.fitnesstracker.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {
    private String username;
    private String password;
    private List<CalorieEntry> calorieEntries;
    private List<WorkoutSession> workoutSessions;
    
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.calorieEntries = new ArrayList<>();
        this.workoutSessions = new ArrayList<>();
    }
    
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public List<CalorieEntry> getCalorieEntries() { return calorieEntries; }
    public List<WorkoutSession> getWorkoutSessions() { return workoutSessions; }
    
    public void addCalorieEntry(CalorieEntry entry) {
        calorieEntries.add(entry);
    }
    
    public void addWorkoutSession(WorkoutSession session) {
        workoutSessions.add(session);
    }
    
    public int getTotalCaloriesConsumed() {
        int total = 0;
        for (CalorieEntry entry : calorieEntries) {
            total += entry.getCalories();
        }
        return total;
    }
    
    public int getTotalCaloriesBurned() {
        int total = 0;
        for (WorkoutSession session : workoutSessions) {
            total += session.getCaloriesBurned();
        }
        return total;
    }
}