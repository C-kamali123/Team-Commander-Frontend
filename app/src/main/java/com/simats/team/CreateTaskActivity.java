package com.simats.team;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateTaskActivity extends AppCompatActivity {

    private EditText edtTaskName, edtDescription, edtAssignMember, edtDueDate, edtDueTime, edtPriority;
    private Button btnCreateTask;
    private LinearLayout llBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_create_task);

        // Bind Views
        edtTaskName = findViewById(R.id.edtTaskName);
        edtDescription = findViewById(R.id.edtDescription);
        edtAssignMember = findViewById(R.id.edtAssignMember);
        edtDueDate = findViewById(R.id.edtDueDate);
        edtDueTime = findViewById(R.id.edtDueTime);
        edtPriority = findViewById(R.id.edtPriority);
        btnCreateTask = findViewById(R.id.btnCreateTask);
        llBack = findViewById(R.id.llBack);

        // Back button
        if (llBack != null) {
            llBack.setOnClickListener(v -> finish());
        }

        // Create Task Button
        if (btnCreateTask != null) {
            btnCreateTask.setOnClickListener(v -> {
                String taskName = edtTaskName.getText().toString().trim();
                if (taskName.isEmpty()) {
                    Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                // Logic to save the task would go here
                
                Toast.makeText(this, "Task Created Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }

        // Optional: Add listeners for Date/Time/Member/Priority to open pickers or dialogs
    }
}