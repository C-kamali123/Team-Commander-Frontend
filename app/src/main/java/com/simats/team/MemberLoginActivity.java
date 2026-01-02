package com.simats.team;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MemberLoginActivity extends AppCompatActivity {

    private EditText edtEmail, edtPassword;
    private Button btnLogin;
    private LinearLayout llBack;
    private TextView txtRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        setContentView(R.layout.activity_member_login);

        // Bind Views
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        llBack = findViewById(R.id.llBack);
        txtRegister = findViewById(R.id.txtRegister);

        // Back button
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Login button logic -> REDIRECT TO MEMBER DASHBOARD
        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                String email = (edtEmail != null) ? edtEmail.getText().toString().trim() : "";
                String pass = (edtPassword != null) ? edtPassword.getText().toString().trim() : "";

                if (email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Member Login Successful!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate to Member Dashboard
                    Intent intent = new Intent(MemberLoginActivity.this, MemberDashboardActivity.class);
                    // Clear activity stack
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }
            });
        }

        // Register link - Navigate to MemberRegisterActivity
        if (txtRegister != null) {
            txtRegister.setOnClickListener(v -> {
                Intent intent = new Intent(MemberLoginActivity.this, MemberRegisterActivity.class);
                startActivity(intent);
            });
        }
    }
}