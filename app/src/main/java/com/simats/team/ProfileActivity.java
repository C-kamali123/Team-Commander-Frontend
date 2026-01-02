package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_profile);

        // --- TOOLBAR ---
        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        ImageView btnEdit = findViewById(R.id.btnEdit);
        if (btnEdit != null) {
            btnEdit.setOnClickListener(v -> {
                // Future implementation for editing profile
            });
        }

        // --- SETTINGS NAVIGATION ---
        RelativeLayout layoutNotificationSettings = findViewById(R.id.layoutNotificationSettings);
        if (layoutNotificationSettings != null) {
            layoutNotificationSettings.setOnClickListener(v -> {
                startActivity(new Intent(ProfileActivity.this, NotificationsSentActivity.class));
            });
        }

        RelativeLayout layoutReportsHistory = findViewById(R.id.layoutReportsHistory);
        if (layoutReportsHistory != null) {
            layoutReportsHistory.setOnClickListener(v -> {
                startActivity(new Intent(ProfileActivity.this, ReportsHistoryActivity.class));
            });
        }

        // --- LOGOUT LOGIC ---
        Button btnLogout = findViewById(R.id.btnLogout);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                // Navigate back to SplashActivity
                Intent intent = new Intent(ProfileActivity.this, SplashActivity.class);
                // Clear the entire activity stack so the user starts fresh
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }

        // --- BOTTOM NAVIGATION ---
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_profile);
            bottomNavigation.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_dashboard) {
                    startActivity(new Intent(ProfileActivity.this, AdminDashboardActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_tasks) {
                    startActivity(new Intent(ProfileActivity.this, AllTasksActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_events) {
                    startActivity(new Intent(ProfileActivity.this, EventsActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    return true;
                }
                return false;
            });
        }
    }
}