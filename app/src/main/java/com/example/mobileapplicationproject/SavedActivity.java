package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class SavedActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private LinearLayout savedMealsContainer;
    private TextView emptyMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved);

        databaseHelper = new DatabaseHelper(this);

        savedMealsContainer = findViewById(R.id.savedMealsContainer);
        emptyMessage = findViewById(R.id.emptyMessage);

        findViewById(R.id.navDiscover).setOnClickListener(v -> {
            Intent intent = new Intent(SavedActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        displaySavedMeals();
    }


    private void displaySavedMeals() {

        savedMealsContainer.removeAllViews();

        android.database.Cursor cursor = databaseHelper.getAllMeals();

        if (cursor.getCount() == 0) {
            emptyMessage.setVisibility(View.VISIBLE);
            cursor.close();
            return;
        }

        emptyMessage.setVisibility(View.GONE);

        while (cursor.moveToNext()) {

            String meal = cursor.getString(
                    cursor.getColumnIndexOrThrow("meal_name")
            );

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(12, 12, 12, 12);
            row.setGravity(android.view.Gravity.CENTER_VERTICAL);
            row.setBackgroundColor(android.graphics.Color.rgb(245, 245, 245));

            TextView mealName = new TextView(this);
            mealName.setText(meal);
            mealName.setTextSize(14);
            mealName.setTextColor(android.graphics.Color.rgb(34, 34, 34));

            mealName.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1
            ));

            Button removeButton = new Button(this);
            removeButton.setText("Remove");
            removeButton.setTextSize(11);

            removeButton.setOnClickListener(v -> {
                databaseHelper.deleteMeal(meal);
                displaySavedMeals();
            });

            row.addView(mealName);
            row.addView(removeButton);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 10);

            row.setLayoutParams(params);

            savedMealsContainer.addView(row);
        }

        cursor.close();
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("SavedActivity", "onStart: Activity is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("SavedActivity", "onResume: Activity is active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("SavedActivity", "onPause: Activity is losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("SavedActivity", "onStop: Activity is no longer visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("SavedActivity", "onDestroy: Activity is being destroyed");
    }

}
