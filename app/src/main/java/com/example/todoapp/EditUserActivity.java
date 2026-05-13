package com.example.todoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditUserActivity extends AppCompatActivity {

    // Views
    EditText username, email;
    Button saveBtn;

    // Database helper
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect XML layout
        setContentView(R.layout.dialog_edit_user);

// Initialize database
        db = new DatabaseHelper(this);

// Connect views with XML IDs
        username = findViewById(R.id.dialogUsername);
        email = findViewById(R.id.dialogEmail);
        saveBtn = findViewById(R.id.saveBtn);

        // Save button action
        saveBtn.setOnClickListener(v -> {

            String name = username.getText().toString().trim();
            String mail = email.getText().toString().trim();

            // Validation
            if (name.isEmpty() || mail.isEmpty()) {

                Toast.makeText(
                        EditUserActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Insert into SQLite database
            db.insertUser(name, mail);

            // Success message
            Toast.makeText(
                    EditUserActivity.this,
                    "User Info Saved Successfully!",
                    Toast.LENGTH_SHORT
            ).show();

            // Close activity
            finish();
        });
    }
}