package com.example.fitnesstracker.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.fitnesstracker.models.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String PREFS_NAME = "FitnessTrackerPrefs";
    private static final String KEY_USERS = "users";
    private static final String KEY_CURRENT_USER = "current_user";
    
    private SharedPreferences prefs;
    private Gson gson;
    
    public DataManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }
    
    public void saveUsers(List<User> users) {
        String json = gson.toJson(users);
        prefs.edit().putString(KEY_USERS, json).apply();
    }
    
    public List<User> getUsers() {
        String json = prefs.getString(KEY_USERS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<User>>(){}.getType();
        return gson.fromJson(json, type);
    }
    
    public void saveCurrentUser(User user) {
        String json = gson.toJson(user);
        prefs.edit().putString(KEY_CURRENT_USER, json).apply();
        
        // Update user in users list
        List<User> users = getUsers();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(user.getUsername())) {
                users.set(i, user);
                saveUsers(users);
                break;
            }
        }
    }
    
    public User getCurrentUser() {
        String json = prefs.getString(KEY_CURRENT_USER, null);
        if (json == null) return null;
        return gson.fromJson(json, User.class);
    }
    
    public void clearCurrentUser() {
        prefs.edit().remove(KEY_CURRENT_USER).apply();
    }
}