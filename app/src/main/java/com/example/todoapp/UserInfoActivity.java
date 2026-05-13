package com.example.todoapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class UserInfoActivity extends AppCompatActivity {

    Button editInfoBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        // ================= INITIALIZE BUTTONS =================

        editInfoBtn = findViewById(R.id.editInfoBtn);

        logoutBtn = findViewById(R.id.logoutBtn);

        // ================= EDIT INFO BUTTON =================

        editInfoBtn.setOnClickListener(v -> {

            // Inflate Custom Dialog Layout
            View view = LayoutInflater.from(this)
                    .inflate(R.layout.dialog_edit_user, null);

            // Initialize EditTexts
            EditText username = view.findViewById(R.id.dialogUsername);

            EditText email = view.findViewById(R.id.dialogEmail);

            // Create Dialog
            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle("Edit Info")
                    .setView(view)
                    .setPositiveButton("OK", null)
                    .setNegativeButton("Cancel", null)
                    .create();

            dialog.show();

            // Handle OK Button
            Button okBtn = dialog.getButton(AlertDialog.BUTTON_POSITIVE);

            okBtn.setOnClickListener(btn -> {

                String name = username.getText().toString().trim();

                String mail = email.getText().toString().trim();

                if (!name.isEmpty() && !mail.isEmpty()) {

                    Toast.makeText(this,
                            "Updated Successfully!",
                            Toast.LENGTH_SHORT).show();

                    dialog.dismiss();
                }
                else {

                    Toast.makeText(this,
                            "Fill all fields",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });

        // ================= SIGN OUT BUTTON =================

        logoutBtn.setOnClickListener(v -> {

            // Inflate Custom Signout Dialog
            View view = getLayoutInflater()
                    .inflate(R.layout.dialog_signout, null);

            // Initialize Buttons
            AppCompatButton btnOk = view.findViewById(R.id.btnOk);

            AppCompatButton btnCancel = view.findViewById(R.id.btnCancel);

            // Create Dialog
            AlertDialog dialog = new AlertDialog.Builder(UserInfoActivity.this)
                    .setView(view)
                    .create();

            dialog.show();

            // ================= OK BUTTON =================

            btnOk.setOnClickListener(btn -> {

                Intent intent = new Intent(
                        UserInfoActivity.this,
                        LoginActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);

                dialog.dismiss();
            });

            // ================= CANCEL BUTTON =================

            btnCancel.setOnClickListener(btn -> dialog.dismiss());
        });
    }
}