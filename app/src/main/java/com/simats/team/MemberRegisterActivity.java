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

public class MemberRegisterActivity extends AppCompatActivity {

    private EditText edtFullName, edtEmail, edtRole, edtPassword, edtConfirmPassword;
    private Button btnRegister;
    private LinearLayout llBack;
    private TextView txtLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_member_register);

        // Bind Views
        edtFullName = findViewById(R.id.edtFullName);
        edtEmail = findViewById(R.id.edtEmail);
        edtRole = findViewById(R.id.edtRole);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        llBack = findViewById(R.id.llBack);
        txtLogin = findViewById(R.id.txtLogin);

        // Back button action
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Login link action
        if (txtLogin != null) {
            txtLogin.setOnClickListener(v -> {
                Intent intent = new Intent(MemberRegisterActivity.this, MemberLoginActivity.class);
                startActivity(intent);
                finish();
            });
        }

        // Register action
        if (btnRegister != null) {
            btnRegister.setOnClickListener(v -> {
                String name = edtFullName.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                String pass = edtPassword.getText().toString().trim();
                String confirmPass = edtConfirmPassword.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!pass.equals(confirmPass)) {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Success
                Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_SHORT).show();
                // Navigate to Member Dashboard here in the future
                finish(); 
            });
        }
    }
}