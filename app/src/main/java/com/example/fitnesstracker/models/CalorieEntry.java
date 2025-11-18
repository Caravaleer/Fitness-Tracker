package com.example.fitnesstracker.models;

import java.io.Serializable;

public class CalorieEntry implements Serializable {
    private String foodName;
    private int calories;
    private long timestamp;
    
    public CalorieEntry(String foodName, int calories) {
        this.foodName = foodName;
        this.calories = calories;
        this.timestamp = System.currentTimeMillis();
    }
    
    public String getFoodName() { return foodName; }
    public int getCalories() { return calories; }
    public long getTimestamp() { return timestamp; }
}