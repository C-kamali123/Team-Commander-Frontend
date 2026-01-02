package com.simats.team;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateEventActivity extends AppCompatActivity {

    private EditText edtEventName, edtDescription, edtEventPlace, edtDate, edtTime;
    private Button btnCreateEvent;
    private LinearLayout llBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_create_event);

        // Bind Views
        edtEventName = findViewById(R.id.edtEventName);
        edtDescription = findViewById(R.id.edtDescription);
        edtEventPlace = findViewById(R.id.edtEventPlace);
        edtDate = findViewById(R.id.edtDate);
        edtTime = findViewById(R.id.edtTime);
        btnCreateEvent = findViewById(R.id.btnCreateEvent);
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

        // Create Event Button
        if (btnCreateEvent != null) {
            btnCreateEvent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String eventName = edtEventName.getText().toString().trim();
                    if (eventName.isEmpty()) {
                        Toast.makeText(CreateEventActivity.this, "Please enter an event name", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Logic to save the event would go here
                    
                    Toast.makeText(CreateEventActivity.this, "Event Created Successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }
    }
}