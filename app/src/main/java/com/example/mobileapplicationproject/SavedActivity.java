package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.Toast;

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

        findViewById(R.id.navSaved).setOnClickListener(v ->
                Toast.makeText(this, "You're already on Saved!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.navJobs).setOnClickListener(v -> {
            Intent intent = new Intent(SavedActivity.this, JobsActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navProfile).setOnClickListener(v -> {
            Intent intent = new Intent(SavedActivity.this, ProfileActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void displaySavedShops() {

        savedMealsContainer.removeAllViews();

        android.database.Cursor cursor = databaseHelper.getAllShops();

        if (cursor.getCount() == 0) {
            emptyMessage.setVisibility(View.VISIBLE);
            cursor.close();
            return;
        }

        emptyMessage.setVisibility(View.GONE);

        while (cursor.moveToNext()) {

            String shop = cursor.getString(
                    cursor.getColumnIndexOrThrow("shop_name")
            );

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(12, 12, 12, 12);
            row.setGravity(android.view.Gravity.CENTER_VERTICAL);
            row.setBackgroundColor(android.graphics.Color.rgb(245, 245, 245));

            TextView shopName = new TextView(this);
            shopName.setText(shop);
            shopName.setTextSize(14);
            shopName.setTextColor(android.graphics.Color.rgb(34, 34, 34));

            shopName.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1
            ));

            Button viewButton = new Button(this);
            viewButton.setText("View");
            viewButton.setTextSize(11);

            viewButton.setOnClickListener(v -> {
                Intent intent = new Intent(SavedActivity.this, RestaurantActivity.class);
                intent.putExtra("RESTAURANT_NAME", shop);
                startActivity(intent);
            });

            Button removeButton = new Button(this);
            removeButton.setText("Remove");
            removeButton.setTextSize(11);

            removeButton.setOnClickListener(v -> {
                databaseHelper.deleteShop(shop);
                displaySavedShops();
            });

            row.addView(shopName);
            row.addView(viewButton);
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
        displaySavedShops();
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
