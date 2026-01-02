package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SelectRoleActivity extends AppCompatActivity {

    private CardView cardAdmin, cardMember;
    private LinearLayout llBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        setContentView(R.layout.activity_select_role);

        // Bind Views - matching IDs in activity_select_role.xml
        cardAdmin = findViewById(R.id.cardAdmin);
        cardMember = findViewById(R.id.cardMember);
        llBack = findViewById(R.id.llBack);

        // Back button
        if (llBack != null) {
            llBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        // Admin Card Click -> Go to Admin Login
        if (cardAdmin != null) {
            cardAdmin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(SelectRoleActivity.this, AdminLoginActivity.class);
                    startActivity(intent);
                }
            });
        }

        // Member Card Click -> Navigate to Member Login
        if (cardMember != null) {
            cardMember.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(SelectRoleActivity.this, MemberLoginActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}