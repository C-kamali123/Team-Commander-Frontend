package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Remove Toolbar / ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        setContentView(R.layout.activity_welcome);

        btnLogin = findViewById(R.id.btnWelcomeLogin);
        btnRegister = findViewById(R.id.btnWelcomeRegister);

        // When user clicks login, they must first select a role
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, SelectRoleActivity.class);
            startActivity(intent);
        });

        // When user clicks register, they must also first select a role
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, SelectRoleActivity.class);
            startActivity(intent);
        });
    }
}