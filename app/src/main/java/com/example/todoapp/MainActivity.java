package com.example.todoapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button addTodoBtn, devInfoBtn;

    DatabaseHelper db;
    TaskAdapter adapter;
    ArrayList<TaskModel> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI Components
        recyclerView = findViewById(R.id.recyclerView);
        addTodoBtn = findViewById(R.id.addTodoBtn);
        devInfoBtn = findViewById(R.id.devInfoBtn);

        // Database
        db = new DatabaseHelper(this);

        // Load Tasks
        loadTasks();

        // RecyclerView Setup
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(this, taskList, db);

        recyclerView.setAdapter(adapter);

        // Add To-Do Button
        addTodoBtn.setOnClickListener(v -> showAddTaskDialog());

        // Developer Info Button
        devInfoBtn.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, DeveloperActivity.class);

            startActivity(intent);
        });
    }

    // ================= LOAD TASKS =================

    private void loadTasks() {

        taskList = db.getAllTasks();

        if (taskList == null) {

            taskList = new ArrayList<>();
        }
    }

    // ================= CUSTOM ADD TASK DIALOG =================

    private void showAddTaskDialog() {

        // Inflate Custom Dialog Layout
        View view = getLayoutInflater().inflate(R.layout.task_layout, null);

        // Initialize Views
        EditText input = view.findViewById(R.id.todoInput);

        MaterialButton okBtn = view.findViewById(R.id.okBtn);

        MaterialButton cancelBtn = view.findViewById(R.id.cancelBtn);

        // Create Dialog
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .create();

        dialog.show();

        // OK Button Click
        okBtn.setOnClickListener(v -> {

            String task = input.getText().toString().trim();

            if (!task.isEmpty()) {

                // Insert Task into Database
                db.insertTask(task);

                // Reload Updated Task List
                loadTasks();

                // Refresh RecyclerView
                adapter.updateList(taskList);

                // Close Dialog
                dialog.dismiss();
            }
            else {

                input.setError("Please Enter a Task");
            }
        });

        // Cancel Button Click
        cancelBtn.setOnClickListener(v -> dialog.dismiss());
    }
}
