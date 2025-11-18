package com.example.fitnesstracker;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.fitnesstracker.models.User;
import com.example.fitnesstracker.models.WorkoutSession;
import com.example.fitnesstracker.utils.DataManager;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TextView tvWelcome, tvCaloriesConsumed, tvCaloriesBurned, tvWorkouts;
    private CardView cardCalories, cardWorkoutPlans, cardWorkoutTracking;
    private Button btnLogout;
    private BarChart chartCalories;
    private DataManager dataManager;
    private User currentUser;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        dataManager = new DataManager(this);
        currentUser = dataManager.getCurrentUser();
        
        if (currentUser == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        
        initViews();
        setupListeners();
        updateDashboard();
    }
    
    private void initViews() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvCaloriesConsumed = findViewById(R.id.tvCaloriesConsumed);
        tvCaloriesBurned = findViewById(R.id.tvCaloriesBurned);
        tvWorkouts = findViewById(R.id.tvWorkouts);
        cardCalories = findViewById(R.id.cardCalories);
        cardWorkoutPlans = findViewById(R.id.cardWorkoutPlans);
        cardWorkoutTracking = findViewById(R.id.cardWorkoutTracking);
        btnLogout = findViewById(R.id.btnLogout);
        chartCalories = findViewById(R.id.chartCalories);
    }
    
    private void setupListeners() {
        cardCalories.setOnClickListener(v -> 
            startActivity(new Intent(this, CalorieTrackingActivity.class)));
        
        cardWorkoutPlans.setOnClickListener(v -> 
            startActivity(new Intent(this, WorkoutPlansActivity.class)));
        
        cardWorkoutTracking.setOnClickListener(v -> 
            startActivity(new Intent(this, WorkoutTrackingActivity.class)));
        
        btnLogout.setOnClickListener(v -> {
            dataManager.clearCurrentUser();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        currentUser = dataManager.getCurrentUser();
        updateDashboard();
    }
    
    private void updateDashboard() {
        tvWelcome.setText("Welcome, " + currentUser.getUsername() + "!");
        tvCaloriesConsumed.setText(currentUser.getTotalCaloriesConsumed() + " cal");
        tvCaloriesBurned.setText(currentUser.getTotalCaloriesBurned() + " cal");
        tvWorkouts.setText(currentUser.getWorkoutSessions().size() + " workouts");
        
        setupChart();
    }
    
    private void setupChart() {
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, currentUser.getTotalCaloriesConsumed()));
        entries.add(new BarEntry(1, currentUser.getTotalCaloriesBurned()));
        
        BarDataSet dataSet = new BarDataSet(entries, "Calories");
        dataSet.setColors(Color.rgb(255, 152, 0), Color.rgb(76, 175, 80));
        dataSet.setValueTextSize(12f);
        
        BarData data = new BarData(dataSet);
        chartCalories.setData(data);
        chartCalories.getDescription().setEnabled(false);
        chartCalories.getLegend().setEnabled(false);
        chartCalories.getAxisLeft().setAxisMinimum(0);
        chartCalories.getAxisRight().setEnabled(false);
        chartCalories.getXAxis().setEnabled(false);
        chartCalories.animateY(1000);
        chartCalories.invalidate();
    }
}