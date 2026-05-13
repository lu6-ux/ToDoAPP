package com.example.todoapp;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private ArrayList<TaskModel> taskList;
    private final Context context;
    private final DatabaseHelper db;

    public TaskAdapter(Context context, ArrayList<TaskModel> taskList, DatabaseHelper db) {
        this.context = context;
        this.taskList = taskList;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Use the PURPLE CARD layout for the list rows
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TaskModel task = taskList.get(position);

        // Display the task name on the card
        holder.taskNameTextView.setText(task.getTask());

        // --- DELETE ICON LOGIC ---
        holder.deleteIcon.setOnClickListener(v -> {
            db.deleteTask(task.getId()); // Delete from DB
            taskList.remove(position);   // Remove from List
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, taskList.size());
            Toast.makeText(context, "Task Deleted", Toast.LENGTH_SHORT).show();
        });

        // --- EDIT ICON LOGIC ---
        holder.editIcon.setOnClickListener(v -> {
            showEditDialog(task, position);
        });
    }

    private void showEditDialog(TaskModel task, int position) {
        // Inflate the GREY UML-style layout for the popup
        View view = LayoutInflater.from(context).inflate(R.layout.task_layout, null);

        EditText input = view.findViewById(R.id.todoInput);
        Button okBtn = view.findViewById(R.id.okBtn);
        Button cancelBtn = view.findViewById(R.id.cancelBtn);

        // Set current text into the dialog
        input.setText(task.getTask());

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        // Make background transparent so rounded corners show
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        okBtn.setOnClickListener(v -> {
            String updatedTask = input.getText().toString().trim();
            if (!updatedTask.isEmpty()) {
                db.updateTask(task.getId(), updatedTask); // Update DB
                task.setTask(updatedTask);                // Update Local Model
                notifyItemChanged(position);              // Refresh Card on screen
                dialog.dismiss();
                Toast.makeText(context, "Task Updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Task cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });

        cancelBtn.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public void updateList(ArrayList<TaskModel> newList) {
        this.taskList = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView taskNameTextView;
        ImageView editIcon, deleteIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // These IDs must match your item_task.xml
            taskNameTextView = itemView.findViewById(R.id.taskNameTextView);
            editIcon = itemView.findViewById(R.id.editIcon);
            deleteIcon = itemView.findViewById(R.id.deleteIcon);
        }
    }
}