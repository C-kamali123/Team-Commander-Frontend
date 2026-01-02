package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MemberTasksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_member_tasks);

        // Back button functionality
        LinearLayout llBack = findViewById(R.id.llBack);
        if (llBack != null) {
            llBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        // Navigation to Pending Tasks
        TextView chipPending = findViewById(R.id.chipPending);
        if (chipPending != null) {
            chipPending.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberTasksActivity.this, MemberPendingTasksActivity.class);
                    startActivity(intent);
                }
            });
        }

        // Navigation to Completed Tasks
        TextView chipCompleted = findViewById(R.id.chipCompleted);
        if (chipCompleted != null) {
            chipCompleted.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MemberTasksActivity.this, MemberCompletedTasksActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}