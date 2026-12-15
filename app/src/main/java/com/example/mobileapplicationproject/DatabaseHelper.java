package com.example.mobileapplicationproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DetectDines.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_MEALS = "saved_meals";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "meal_name";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_MEALS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT UNIQUE)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEALS);
        onCreate(db);
    }

    // Add a meal
    public boolean addMeal(String mealName) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, mealName);

        long result = db.insert(TABLE_MEALS, null, values);

        return result != -1;
    }

    // Get all saved meals
    public Cursor getAllMeals() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_MEALS,
                null,
                null,
                null,
                null,
                null,
                COLUMN_NAME + " ASC"
        );
    }

    // Delete a saved meal
    public boolean deleteMeal(String mealName) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_MEALS,
                COLUMN_NAME + " = ?",
                new String[]{mealName}
        );

        return result > 0;
    }
}
