package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

public class MemberDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        setContentView(R.layout.activity_member_dashboard);

        // --- TOOLBAR ---
        FrameLayout notificationLayout = findViewById(R.id.notificationLayout);
        if (notificationLayout != null) {
            notificationLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to Messages & Alerts as requested
                    Intent intent = new Intent(MemberDashboardActivity.this, MessagesAlertsActivity.class);
                    startActivity(intent);
                }
            });
        }

        // --- QUICK ACTIONS ---
        MaterialCardView myTasksCard = findViewById(R.id.myTasksCard);
        if (myTasksCard != null) {
            myTasksCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberDashboardActivity.this, MemberTasksActivity.class);
                    startActivity(intent);
                }
            });
        }

        MaterialCardView myEventsCard = findViewById(R.id.myEventsCard);
        if (myEventsCard != null) {
            myEventsCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberDashboardActivity.this, MemberEventsActivity.class);
                    startActivity(intent);
                }
            });
        }

        MaterialCardView dailyReportCard = findViewById(R.id.dailyReportCard);
        if (dailyReportCard != null) {
            dailyReportCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberDashboardActivity.this, MemberDailyReportActivity.class);
                    startActivity(intent);
                }
            });
        }

        MaterialCardView messagesCard = findViewById(R.id.messagesCard);
        if (messagesCard != null) {
            messagesCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberDashboardActivity.this, MessagesAlertsActivity.class);
                    startActivity(intent);
                }
            });
        }

        // --- BOTTOM NAVIGATION ---
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_dashboard);
            bottomNavigation.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_dashboard) {
                    return true;
                } else if (itemId == R.id.nav_tasks) {
                    startActivity(new Intent(MemberDashboardActivity.this, MemberTasksActivity.class));
                    return true;
                } else if (itemId == R.id.nav_events) {
                    startActivity(new Intent(MemberDashboardActivity.this, MemberEventsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(MemberDashboardActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            });
        }
    }
}
