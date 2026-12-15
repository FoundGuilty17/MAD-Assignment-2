
package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.core.view.WindowCompat;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class RestaurantActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private TextView restaurantName;
    private EditText reviewInput;
    private Button submitReviewButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        setContentView(R.layout.activity_restaurant);

        databaseHelper = new DatabaseHelper(this);

        Button saveMeal1 = findViewById(R.id.saveMeal1);
        Button saveMeal2 = findViewById(R.id.saveMeal2);
        Button saveMeal3 = findViewById(R.id.saveMeal3);

        saveMeal1.setOnClickListener(v -> saveMeal("Nasi Lemak Biasa - RM3.50"));
        saveMeal2.setOnClickListener(v -> saveMeal("Nasi Lemak Ayam - RM6.50"));
        saveMeal3.setOnClickListener(v -> saveMeal("Nasi Lemak Special - RM8.00"));

        restaurantName = findViewById(R.id.restaurantName);
        reviewInput = findViewById(R.id.reviewInput);
        reviewInput.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                reviewInput.postDelayed(() -> {
                    reviewInput.requestRectangleOnScreen(
                            new android.graphics.Rect(
                                    0, 0,
                                    reviewInput.getWidth(),
                                    reviewInput.getHeight()
                            ), true
                    );
                }, 300);
            }
        });
        submitReviewButton = findViewById(R.id.submitReviewButton);

        String name = getIntent().getStringExtra("RESTAURANT_NAME");

        if (name != null) {
            restaurantName.setText(name);
        }

        submitReviewButton.setOnClickListener(v -> {

            String review = reviewInput.getText().toString().trim();

            if (review.isEmpty()) {
                reviewInput.setError("Please enter your review");
                return;
            }

            Toast.makeText(this,
                    "Review submitted successfully!",
                    Toast.LENGTH_SHORT).show();

            reviewInput.setText("");
        });

        findViewById(R.id.backButton).setOnClickListener(v -> finish());

    }

    private void saveMeal(String mealName) {

        boolean success = databaseHelper.addMeal(mealName);

        if (success) {
            Toast.makeText(this, "Meal saved successfully!",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Meal already saved!",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("RestaurantActivity", "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("RestaurantActivity", "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("RestaurantActivity", "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("RestaurantActivity", "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("RestaurantActivity", "onDestroy");
    }
}

