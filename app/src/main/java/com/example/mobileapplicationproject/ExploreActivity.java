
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

    private LinearLayout restaurant1, restaurant2, restaurant3, restaurant4;
    private Button categoryAll, categoryRice, categoryNoodles, categoryDrinks;
    private Button budgetAll, budgetUnder10;
    private String selectedBudget = "all";
    private EditText exploreSearch;
    private String selectedCategory = "all";
    private TextView noRestaurantsMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);
        TextView backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());
        exploreSearch = findViewById(R.id.exploreSearch);
        noRestaurantsMessage = findViewById(R.id.noRestaurantsMessage);

        restaurant1 = findViewById(R.id.exploreRestaurant1);
        restaurant2 = findViewById(R.id.exploreRestaurant2);
        restaurant3 = findViewById(R.id.exploreRestaurant3);
        restaurant4 = findViewById(R.id.exploreRestaurant4);

        categoryAll = findViewById(R.id.categoryAll);
        categoryRice = findViewById(R.id.categoryRice);
        categoryNoodles = findViewById(R.id.categoryNoodles);
        categoryDrinks = findViewById(R.id.categoryDrinks);

        budgetAll = findViewById(R.id.budgetAll);
        budgetUnder10 = findViewById(R.id.budgetUnder10);
        budgetAll.setOnClickListener(v -> {
            selectedBudget = "all";
            updateBudgetButtons(budgetAll);
            filterRestaurants();
        });

        budgetUnder10.setOnClickListener(v -> {
            selectedBudget = "under10";
            updateBudgetButtons(budgetUnder10);
            filterRestaurants();
        });

        restaurant1.setOnClickListener(v -> openRestaurant("Nasi Lemak Corner"));
        restaurant2.setOnClickListener(v -> openRestaurant("Warung Siswa"));
        restaurant3.setOnClickListener(v -> openRestaurant("Mamak Express"));
        restaurant4.setOnClickListener(v -> openRestaurant("Teh Tarik Stop"));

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

    private void updateBudgetButtons(Button selected) {

        Button[] buttons = {budgetAll, budgetUnder10};

        for (Button button : buttons) {
            if (button == selected) {
                button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.rgb(68, 68, 68)));
                button.setTextColor(Color.WHITE);
            } else {
                button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.rgb(238, 238, 238)));
                button.setTextColor(Color.rgb(51, 51, 51));
            }
        }
    }

    private void filterCategory(String category) {
        selectedCategory = category;
        filterRestaurants();
    }


    private void filterRestaurants() {

        String query = exploreSearch.getText().toString().toLowerCase().trim();

        boolean showRestaurant1 =
                (selectedCategory.equals("all") || selectedCategory.equals("rice"))
                        && (selectedBudget.equals("all") || 12.00 <= 10.00)
                        && ("nasi lemak corner".contains(query)
                        || "malaysian food".contains(query)
                        || "rice".contains(query));

        boolean showRestaurant2 =
                (selectedCategory.equals("all") || selectedCategory.equals("rice"))
                        && (selectedBudget.equals("all") || 9.00 <= 10.00)
                        && ("warung siswa".contains(query)
                        || "local food".contains(query)
                        || "rice".contains(query));

        boolean showRestaurant3 =
                (selectedCategory.equals("all") || selectedCategory.equals("noodles"))
                        && (selectedBudget.equals("all") || 7.00 <= 10.00)
                        && ("mamak express".contains(query)
                        || "noodles".contains(query)
                        || "roti".contains(query));

        boolean showRestaurant4 =
                (selectedCategory.equals("all") || selectedCategory.equals("drinks"))
                        && (selectedBudget.equals("all") || 5.00 <= 10.00)
                        && ("teh tarik stop".contains(query)
                        || "drinks".contains(query)
                        || "refreshments".contains(query)
                        || "teh tarik".contains(query));

        restaurant1.setVisibility(showRestaurant1 ? View.VISIBLE : View.GONE);
        restaurant2.setVisibility(showRestaurant2 ? View.VISIBLE : View.GONE);
        restaurant3.setVisibility(showRestaurant3 ? View.VISIBLE : View.GONE);
        restaurant4.setVisibility(showRestaurant4 ? View.VISIBLE : View.GONE);

        noRestaurantsMessage.setVisibility(
                (!showRestaurant1 && !showRestaurant2
                        && !showRestaurant3 && !showRestaurant4)
                        ? View.VISIBLE : View.GONE
        );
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
