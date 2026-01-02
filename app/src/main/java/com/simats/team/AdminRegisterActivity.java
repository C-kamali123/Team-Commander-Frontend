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

public class AdminRegisterActivity extends AppCompatActivity {

    private EditText edtName, edtEmail, edtPassword, edtConfirmPassword;
    private Button btnRegister;
    private LinearLayout llBack;
    private TextView txtLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_admin_register);

        // Bind Views
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        llBack = findViewById(R.id.llBack);
        txtLogin = findViewById(R.id.txtLogin);

        // Back button action
        if (llBack != null) {
            llBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        // Login link action
        if (txtLogin != null) {
            txtLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AdminRegisterActivity.this, AdminLoginActivity.class);
                    startActivity(intent);
                    finish();
                }
            });
        }

        // Register action -> GO TO DASHBOARD
        if (btnRegister != null) {
            btnRegister.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Simple validation
                    String name = (edtName != null) ? edtName.getText().toString().trim() : "";
                    String email = (edtEmail != null) ? edtEmail.getText().toString().trim() : "";
                    String pass = (edtPassword != null) ? edtPassword.getText().toString().trim() : "";
                    String confirmPass = (edtConfirmPassword != null) ? edtConfirmPassword.getText().toString().trim() : "";

                    if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                        Toast.makeText(AdminRegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (!pass.equals(confirmPass)) {
                        Toast.makeText(AdminRegisterActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Success feedback
                    Toast.makeText(AdminRegisterActivity.this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                    
                    // Navigate to Dashboard
                    Intent intent = new Intent(AdminRegisterActivity.this, AdminLoginActivity.class);
                    // Add flags to clear activity stack
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }
            });
        }
    }
}