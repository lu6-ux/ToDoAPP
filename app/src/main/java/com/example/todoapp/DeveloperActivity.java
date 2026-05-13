package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DeveloperActivity extends AppCompatActivity {

    Button editInfoBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developer);

        editInfoBtn = findViewById(R.id.editInfoBtn);

        // 👉 NAVIGATE TO USER INFO SCREEN
        editInfoBtn.setOnClickListener(v -> {
            Intent intent = new Intent(DeveloperActivity.this, UserInfoActivity.class);
            startActivity(intent);
        });
    }
}