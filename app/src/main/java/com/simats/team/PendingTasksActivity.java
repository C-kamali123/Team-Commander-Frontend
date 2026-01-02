package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PendingTasksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide ActionBar for a clean look
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_pending_tasks);

        // Back button functionality
        LinearLayout llBack = findViewById(R.id.llBack);
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Navigation to other filter slides
        TextView chipAll = findViewById(R.id.chipAll);
        if (chipAll != null) {
            chipAll.setOnClickListener(v -> {
                startActivity(new Intent(this, AllTasksActivity.class));
                finish();
            });
        }

        TextView chipCompleted = findViewById(R.id.chipCompleted);
        if (chipCompleted != null) {
            chipCompleted.setOnClickListener(v -> {
                startActivity(new Intent(this, CompletedTasksActivity.class));
                finish();
            });
        }

        TextView chipOverdue = findViewById(R.id.chipOverdue);
        if (chipOverdue != null) {
            chipOverdue.setOnClickListener(v -> {
                startActivity(new Intent(this, OverdueTasksActivity.class));
                finish();
            });
        }
    }
}