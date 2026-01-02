package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Ensure ActionBar is hidden for clean dashboard look
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_admin_dashboard);
        
        // --- TOOLBAR ---
        FrameLayout notificationLayout = findViewById(R.id.notificationLayout);
        if (notificationLayout != null) {
            notificationLayout.setOnClickListener(v -> {
                startActivity(new Intent(AdminDashboardActivity.this, NotificationsSentActivity.class));
            });
        }

        // --- BOTTOM NAVIGATION ---
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_dashboard);
            bottomNavigation.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_tasks) {
                    startActivity(new Intent(AdminDashboardActivity.this, AllTasksActivity.class));
                    return true;
                } else if (itemId == R.id.nav_events) {
                    startActivity(new Intent(AdminDashboardActivity.this, EventsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(AdminDashboardActivity.this, ProfileActivity.class));
                    return true;
                } else if (itemId == R.id.nav_dashboard) {
                    return true;
                }
                return false;
            });
        }

        // --- SUMMARY CARDS ---
        MaterialCardView totalMembersCard = findViewById(R.id.totalMembersCard);
        if (totalMembersCard != null) {
            totalMembersCard.setOnClickListener(v -> startActivity(new Intent(this, TeamMembersActivity.class)));
        }

        MaterialCardView totalTasksCard = findViewById(R.id.totalTasksCard);
        if (totalTasksCard != null) {
            totalTasksCard.setOnClickListener(v -> startActivity(new Intent(this, AllTasksActivity.class)));
        }

        MaterialCardView todaysEventsCard = findViewById(R.id.todaysEventsCard);
        if (todaysEventsCard != null) {
            todaysEventsCard.setOnClickListener(v -> startActivity(new Intent(this, EventsActivity.class)));
        }

        MaterialCardView pendingWorkCard = findViewById(R.id.pendingWorkCard);
        if (pendingWorkCard != null) {
            pendingWorkCard.setOnClickListener(v -> startActivity(new Intent(this, PendingWorkActivity.class)));
        }

        // --- QUICK ACTIONS ---
        MaterialCardView createTaskCard = findViewById(R.id.createTaskCard);
        if (createTaskCard != null) {
            createTaskCard.setOnClickListener(v -> startActivity(new Intent(this, CreateTaskActivity.class)));
        }

        MaterialCardView createEventCard = findViewById(R.id.createEventCard);
        if (createEventCard != null) {
            createEventCard.setOnClickListener(v -> startActivity(new Intent(this, CreateEventActivity.class)));
        }

        MaterialCardView addMemberCard = findViewById(R.id.addMemberCard);
        if (addMemberCard != null) {
            addMemberCard.setOnClickListener(v -> startActivity(new Intent(this, MemberRegisterActivity.class)));
        }

        MaterialCardView dailyStatusCard = findViewById(R.id.dailyStatusCard);
        if (dailyStatusCard != null) {
            dailyStatusCard.setOnClickListener(v -> startActivity(new Intent(this, DailyStatusActivity.class)));
        }
    }
}