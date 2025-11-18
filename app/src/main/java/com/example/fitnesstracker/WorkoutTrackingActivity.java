package com.example.fitnesstracker;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fitnesstracker.models.User;
import com.example.fitnesstracker.models.WorkoutSession;
import com.example.fitnesstracker.utils.DataManager;
import java.util.Locale;

public class WorkoutTrackingActivity extends AppCompatActivity {
    private EditText etWorkoutName, etReps;
    private TextView tvTimer, tvCaloriesEstimate;
    private Button btnStartTimer, btnStopTimer, btnSaveWorkout, btnBack;
    private DataManager dataManager;
    private User currentUser;
    
    private int seconds = 0;
    private boolean isTimerRunning = false;
    private Handler handler = new Handler();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_tracking);
        
        dataManager = new DataManager(this);
        currentUser = dataManager.getCurrentUser();
        
        etWorkoutName = findViewById(R.id.etWorkoutName);
        etReps = findViewById(R.id.etReps);
        tvTimer = findViewById(R.id.tvTimer);
        tvCaloriesEstimate = findViewById(R.id.tvCaloriesEstimate);
        btnStartTimer = findViewById(R.id.btnStartTimer);
        btnStopTimer = findViewById(R.id.btnStopTimer);
        btnSaveWorkout = findViewById(R.id.btnSaveWorkout);
        btnBack = findViewById(R.id.btnBack);
        
        String planName = getIntent().getStringExtra("plan_name");
        if (planName != null) {
            etWorkoutName.setText(planName);
        }
        
        btnStartTimer.setOnClickListener(v -> startTimer());
        btnStopTimer.setOnClickListener(v -> stopTimer());
        btnSaveWorkout.setOnClickListener(v -> saveWorkout());
        btnBack.setOnClickListener(v -> finish());
        
        updateCalorieEstimate();
    }
    
    private void startTimer() {
        isTimerRunning = true;
        btnStartTimer.setEnabled(false);
        btnStopTimer.setEnabled(true);
        
        handler.post(new Runnable() {
            @Override
            public void run() {
                if (isTimerRunning) {
                    seconds++;
                    updateTimerDisplay();
                    updateCalorieEstimate();
                    handler.postDelayed(this, 1000);
                }
            }
        });
    }
    
    private void stopTimer() {
        isTimerRunning = false;
        btnStartTimer.setEnabled(true);
        btnStopTimer.setEnabled(false);
    }
    
    private void updateTimerDisplay() {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, secs));
    }
    
    private void updateCalorieEstimate() {
        int minutes = seconds / 60;
        int reps = 0;
        
        String repsStr = etReps.getText().toString().trim();
        if (!repsStr.isEmpty()) {
            reps = Integer.parseInt(repsStr);
        }
        
        int estimatedCalories = (minutes * 5) + (int)(reps * 0.5);
        tvCaloriesEstimate.setText("Est. Calories: " + estimatedCalories + " cal");
    }
    
    private void saveWorkout() {
        String workoutName = etWorkoutName.getText().toString().trim();
        String repsStr = etReps.getText().toString().trim();
        
        if (workoutName.isEmpty() || repsStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int reps = Integer.parseInt(repsStr);
        int minutes = seconds / 60;
        
        if (minutes == 0) {
            Toast.makeText(this, "Please use the timer", Toast.LENGTH_SHORT).show();
            return;
        }
        
        WorkoutSession session = new WorkoutSession(workoutName, minutes, reps);
        currentUser.addWorkoutSession(session);
        dataManager.saveCurrentUser(currentUser);
        
        Toast.makeText(this, "Workout saved! Burned " + session.getCaloriesBurned() + " calories", Toast.LENGTH_SHORT).show();
        
        // Reset
        etWorkoutName.setText("");
        etReps.setText("");
        seconds = 0;
        updateTimerDisplay();
        updateCalorieEstimate();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTimer();
    }
}