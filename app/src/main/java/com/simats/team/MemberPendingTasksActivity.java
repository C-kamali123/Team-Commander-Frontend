package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MemberPendingTasksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_member_pending_tasks);

        // Back button
        LinearLayout llBack = findViewById(R.id.llBack);
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Navigation to other task filters
        TextView chipAll = findViewById(R.id.chipAll);
        if (chipAll != null) {
            chipAll.setOnClickListener(v -> {
                startActivity(new Intent(this, MemberTasksActivity.class));
                finish();
            });
        }

        TextView chipCompleted = findViewById(R.id.chipCompleted);
        if (chipCompleted != null) {
            chipCompleted.setOnClickListener(v -> {
                startActivity(new Intent(this, MemberCompletedTasksActivity.class));
                finish();
            });
        }
    }
}