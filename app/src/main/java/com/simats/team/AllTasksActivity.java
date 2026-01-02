package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AllTasksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide ActionBar for a clean look
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_all_tasks);

        // --- BOTTOM NAVIGATION ---
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_tasks);
            bottomNavigation.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_dashboard) {
                    startActivity(new Intent(this, AdminDashboardActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_events) {
                    startActivity(new Intent(this, EventsActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(this, ProfileActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_tasks) {
                    return true;
                }
                return false;
            });
        }

        // 1. Back button functionality
        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // 2. Create Task button click
        Button btnCreateTask = findViewById(R.id.btnCreateTask);
        if (btnCreateTask != null) {
            btnCreateTask.setOnClickListener(v -> {
                startActivity(new Intent(AllTasksActivity.this, CreateTaskActivity.class));
            });
        }

        // 3. Filter Buttons
        TextView chipPending = findViewById(R.id.chipPending); 
        if (chipPending != null) {
            chipPending.setOnClickListener(v -> {
                startActivity(new Intent(this, PendingTasksActivity.class));
            });
        }

        TextView chipCompleted = findViewById(R.id.chipCompleted);
        if (chipCompleted != null) {
            chipCompleted.setOnClickListener(v -> {
                startActivity(new Intent(this, CompletedTasksActivity.class));
            });
        }

        TextView chipOverdue = findViewById(R.id.chipOverdue);
        if (chipOverdue != null) {
            chipOverdue.setOnClickListener(v -> {
                startActivity(new Intent(this, OverdueTasksActivity.class));
            });
        }
    }
}