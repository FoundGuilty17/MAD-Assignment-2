
package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.EditText;
import android.view.View;
import android.widget.Button;
import android.graphics.Color;
import android.widget.TextView;

public class ExploreActivity extends AppCompatActivity {

    private LinearLayout restaurant1, restaurant2, restaurant3;
    private Button categoryAll, categoryRice, categoryNoodles, categoryDrinks;
    private EditText exploreSearch;
    private String selectedCategory = "all";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);
        TextView backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());
        exploreSearch = findViewById(R.id.exploreSearch);

        restaurant1 = findViewById(R.id.exploreRestaurant1);
        restaurant2 = findViewById(R.id.exploreRestaurant2);
        restaurant3 = findViewById(R.id.exploreRestaurant3);

        categoryAll = findViewById(R.id.categoryAll);
        categoryRice = findViewById(R.id.categoryRice);
        categoryNoodles = findViewById(R.id.categoryNoodles);
        categoryDrinks = findViewById(R.id.categoryDrinks);

        restaurant1.setOnClickListener(v -> openRestaurant("Nasi Lemak Corner"));
        restaurant2.setOnClickListener(v -> openRestaurant("Warung Siswa"));
        restaurant3.setOnClickListener(v -> openRestaurant("Mamak Express"));

        categoryAll.setOnClickListener(v -> {
            filterCategory("all");
            updateCategoryButtons(categoryAll);
        });
        categoryRice.setOnClickListener(v -> {
            filterCategory("rice");
            updateCategoryButtons(categoryRice);
        });
        categoryNoodles.setOnClickListener(v -> {
            filterCategory("noodles");
            updateCategoryButtons(categoryNoodles);
        });
        categoryDrinks.setOnClickListener(v -> {
            filterCategory("drinks");
            updateCategoryButtons(categoryDrinks);
        });

        exploreSearch.addTextChangedListener(new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRestaurants();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
            }
        });
    }

    private void filterCategory(String category) {
        selectedCategory = category;
        filterRestaurants();
    }

    private void filterRestaurants() {

        String query = exploreSearch.getText().toString().toLowerCase().trim();

        boolean showRestaurant1 =
                (selectedCategory.equals("all") || selectedCategory.equals("rice"))
                        && ("nasi lemak corner".contains(query)
                        || "malaysian food".contains(query)
                        || "rice".contains(query));

        boolean showRestaurant2 =
                (selectedCategory.equals("all") || selectedCategory.equals("rice"))
                        && ("warung siswa".contains(query)
                        || "local food".contains(query)
                        || "rice".contains(query));

        boolean showRestaurant3 =
                (selectedCategory.equals("all") || selectedCategory.equals("noodles"))
                        && ("mamak express".contains(query)
                        || "noodles".contains(query)
                        || "roti".contains(query));

        restaurant1.setVisibility(showRestaurant1 ? View.VISIBLE : View.GONE);
        restaurant2.setVisibility(showRestaurant2 ? View.VISIBLE : View.GONE);
        restaurant3.setVisibility(showRestaurant3 ? View.VISIBLE : View.GONE);
    }

    private void updateCategoryButtons(Button selected) {

        Button[] buttons = {
                categoryAll,
                categoryRice,
                categoryNoodles,
                categoryDrinks
        };

        for (Button button : buttons) {

            if (button == selected) {
                button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(Color.rgb(68, 68, 68))
                );
                button.setTextColor(Color.WHITE);

            } else {
                button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(Color.rgb(238, 238, 238))
                );
                button.setTextColor(Color.rgb(51, 51, 51));
            }
        }
    }

    private void openRestaurant(String name) {
        Intent intent = new Intent(ExploreActivity.this, RestaurantActivity.class);
        intent.putExtra("RESTAURANT_NAME", name);
        startActivity(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("ExploreActivity", "onStart: Activity is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("ExploreActivity", "onResume: Activity is active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("ExploreActivity", "onPause: Activity is losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("ExploreActivity", "onStop: Activity is no longer visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("ExploreActivity", "onDestroy: Activity is being destroyed");
    }

}
