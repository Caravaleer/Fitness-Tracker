package com.example.fitnesstracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fitnesstracker.models.CalorieEntry;
import com.example.fitnesstracker.models.User;
import com.example.fitnesstracker.utils.DataManager;

public class CalorieTrackingActivity extends AppCompatActivity {
    private EditText etFoodName, etCalories;
    private Button btnAddCalorie, btnBack;
    private TextView tvTotalCalories;
    private LinearLayout llCalorieList;
    private DataManager dataManager;
    private User currentUser;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie_tracking);
        
        dataManager = new DataManager(this);
        currentUser = dataManager.getCurrentUser();
        
        etFoodName = findViewById(R.id.etFoodName);
        etCalories = findViewById(R.id.etCalories);
        btnAddCalorie = findViewById(R.id.btnAddCalorie);
        btnBack = findViewById(R.id.btnBack);
        tvTotalCalories = findViewById(R.id.tvTotalCalories);
        llCalorieList = findViewById(R.id.llCalorieList);
        
        btnAddCalorie.setOnClickListener(v -> addCalorie());
        btnBack.setOnClickListener(v -> finish());
        
        updateUI();
    }
    
    private void addCalorie() {
        String foodName = etFoodName.getText().toString().trim();
        String caloriesStr = etCalories.getText().toString().trim();
        
        if (foodName.isEmpty() || caloriesStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int calories = Integer.parseInt(caloriesStr);
        CalorieEntry entry = new CalorieEntry(foodName, calories);
        currentUser.addCalorieEntry(entry);
        dataManager.saveCurrentUser(currentUser);
        
        etFoodName.setText("");
        etCalories.setText("");
        
        Toast.makeText(this, "Calorie entry added!", Toast.LENGTH_SHORT).show();
        updateUI();
    }
    
    private void updateUI() {
        tvTotalCalories.setText("Total: " + currentUser.getTotalCaloriesConsumed() + " cal");
        llCalorieList.removeAllViews();
        
        for (CalorieEntry entry : currentUser.getCalorieEntries()) {
            View itemView = LayoutInflater.from(this).inflate(R.layout.item_calorie, llCalorieList, false);
            TextView tvFood = itemView.findViewById(R.id.tvFood);
            TextView tvCal = itemView.findViewById(R.id.tvCal);
            
            tvFood.setText(entry.getFoodName());
            tvCal.setText(entry.getCalories() + " cal");
            
            llCalorieList.addView(itemView);
        }
    }
}