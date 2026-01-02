package com.simats.team;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MemberDailyReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_member_daily_report);

        // Back button
        LinearLayout llBack = findViewById(R.id.llBack);
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Submit Status Button
        Button btnSubmitStatus = findViewById(R.id.btnSubmitStatus);
        if (btnSubmitStatus != null) {
            btnSubmitStatus.setOnClickListener(v -> {
                Toast.makeText(this, "Status Submitted Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }
    }
}