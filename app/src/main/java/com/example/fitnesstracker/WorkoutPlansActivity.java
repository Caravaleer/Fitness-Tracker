package com.example.fitnesstracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.fitnesstracker.models.WorkoutPlan;
import java.util.List;

public class WorkoutPlansActivity extends AppCompatActivity {
    private LinearLayout llWorkoutPlans;
    private Button btnBack;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_plans);
        
        llWorkoutPlans = findViewById(R.id.llWorkoutPlans);
        btnBack = findViewById(R.id.btnBack);
        
        btnBack.setOnClickListener(v -> finish());
        
        displayWorkoutPlans();
    }
    
    private void displayWorkoutPlans() {
        List<WorkoutPlan> plans = WorkoutPlan.getDefaultPlans();
        
        for (WorkoutPlan plan : plans) {
            View planView = LayoutInflater.from(this).inflate(R.layout.item_workout_plan, llWorkoutPlans, false);
            
            TextView tvPlanName = planView.findViewById(R.id.tvPlanName);
            TextView tvPlanDesc = planView.findViewById(R.id.tvPlanDesc);
            TextView tvExercises = planView.findViewById(R.id.tvExercises);
            Button btnStartPlan = planView.findViewById(R.id.btnStartPlan);
            
            tvPlanName.setText(plan.getName());
            tvPlanDesc.setText(plan.getDescription());
            
            StringBuilder exercises = new StringBuilder();
            for (WorkoutPlan.Exercise ex : plan.getExercises()) {
                exercises.append("• ").append(ex.getName())
                    .append(": ").append(ex.getSets()).append(" sets × ")
                    .append(ex.getReps()).append(" reps\n");
            }
            tvExercises.setText(exercises.toString());
            
            btnStartPlan.setOnClickListener(v -> {
                Intent intent = new Intent(this, WorkoutTrackingActivity.class);
                intent.putExtra("plan_name", plan.getName());
                startActivity(intent);
            });
            
            llWorkoutPlans.addView(planView);
        }
    }
}