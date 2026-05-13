package com.example.todoapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "TodoDB";
    private static final int DB_VERSION = 2;

    // USER TABLE
    private static final String USER_TABLE = "User";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "username";
    private static final String COL_EMAIL = "email";

    // TASK TABLE
    private static final String TASK_TABLE = "Tasks";
    private static final String TASK_ID = "id";
    private static final String TASK_NAME = "task";
    private static final String TASK_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createUserTable =
                "CREATE TABLE " + USER_TABLE + " ("
                        + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COL_NAME + " TEXT, "
                        + COL_EMAIL + " TEXT)";

        String createTaskTable =
                "CREATE TABLE " + TASK_TABLE + " ("
                        + TASK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + TASK_NAME + " TEXT, "
                        + TASK_STATUS + " INTEGER DEFAULT 0)";

        db.execSQL(createUserTable);
        db.execSQL(createTaskTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + USER_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + TASK_TABLE);
        onCreate(db);
    }

    // ================= USER =================

    public void insertUser(String name, String email) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL("DELETE FROM " + USER_TABLE);

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);

        db.insert(USER_TABLE, null, values);
        db.close();
    }

    public Cursor getUser() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + USER_TABLE + " LIMIT 1", null);
    }

    // ================= TASK =================

    public void insertTask(String task) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(TASK_NAME, task);
        values.put(TASK_STATUS, 0);

        db.insert(TASK_TABLE, null, values);
        db.close();
    }

    public ArrayList<TaskModel> getAllTasks() {

        ArrayList<TaskModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TASK_TABLE, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String task = cursor.getString(1);
                int status = cursor.getInt(2);

                list.add(new TaskModel(id, task, status));

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }

    public void updateStatus(int id, int status) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(TASK_STATUS, status);

        db.update(TASK_TABLE, values, TASK_ID + "=?",
                new String[]{String.valueOf(id)});

        db.close();
    }

    // ✅ FIX 1: THIS WAS MISSING
    public void updateTask(int id, String task) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(TASK_NAME, task);

        db.update(TASK_TABLE, values, TASK_ID + "=?",
                new String[]{String.valueOf(id)});

        db.close();
    }

    public void deleteTask(int id) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(TASK_TABLE, TASK_ID + "=?",
                new String[]{String.valueOf(id)});

        db.close();
    }
}