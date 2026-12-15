
package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText searchBar;
    private View restaurantCard1;
    private View restaurantCard2;
    private TextView chipAll;
    private TextView chipCheap;
    private TextView chipPopular;
    private LocationHelper locationHelper;
    private static final int LOCATION_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        locationHelper = new LocationHelper(this);
        findViewById(R.id.findNearbyButton).setOnClickListener(v -> {
            checkLocationPermission();
        });

        searchBar = findViewById(R.id.searchBar);

        restaurantCard1 = findViewById(R.id.restaurantCard1);
        restaurantCard2 = findViewById(R.id.restaurantCard2);

        chipAll = findViewById(R.id.chipAll);
        chipCheap = findViewById(R.id.chipCheap);
        chipPopular = findViewById(R.id.chipPopular);

        searchBar.addTextChangedListener(new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                String query = s.toString().toLowerCase().trim();

                restaurantCard1.setVisibility(
                        "nasi lemak corner".contains(query)
                                || "malaysian".contains(query)
                                ? View.VISIBLE : View.GONE
                );

                restaurantCard2.setVisibility(
                        "warung siswa".contains(query)
                                || "local food".contains(query)
                                ? View.VISIBLE : View.GONE
                );
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
            }
        });

        chipAll.setOnClickListener(v -> selectCategory(chipAll));

        chipCheap.setOnClickListener(v -> selectCategory(chipCheap));

        chipPopular.setOnClickListener(v -> selectCategory(chipPopular));

        restaurantCard1.setOnClickListener(v -> {

            android.content.Intent intent =
                    new android.content.Intent(
                            MainActivity.this,
                            RestaurantActivity.class
                    );

            intent.putExtra("RESTAURANT_NAME", "Nasi Lemak Corner");

            startActivity(intent);
        });

        restaurantCard2.setOnClickListener(v -> {

            android.content.Intent intent =
                    new android.content.Intent(
                            MainActivity.this,
                            RestaurantActivity.class
                    );

            intent.putExtra("RESTAURANT_NAME", "Warung Siswa");

            startActivity(intent);
        });

        setupNavigation();

        findViewById(R.id.seeAllStalls).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ExploreActivity.class);
            startActivity(intent);
        });
    }

    private void checkLocationPermission() {

        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            findNearbyFood();

        } else {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_CODE
            );
        }
    }

    private void findNearbyFood() {

        Location location = locationHelper.getCurrentLocation(this);

        if (location == null) {
            Toast.makeText(this,
                    "Location unavailable. Please enable GPS and try again.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        String coordinates = location.getLatitude()
                + "," + location.getLongitude();

        Uri mapUri = Uri.parse(
                "geo:" + coordinates + "?q=restaurants"
        );

        Intent intent = new Intent(Intent.ACTION_VIEW, mapUri);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this,
                    "No map application found.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_CODE) {

            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED
                    || ContextCompat.checkSelfPermission(this,
                    Manifest.permission.ACCESS_COARSE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {

                findNearbyFood();

            } else {
                Toast.makeText(this,
                        "Location permission is required.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void selectCategory(TextView selected) {

        TextView[] categories = {
                chipAll, chipCheap, chipPopular
        };

        for (TextView category : categories) {

            if (category == selected) {
                category.setBackgroundColor(Color.rgb(51, 51, 51));
                category.setTextColor(Color.WHITE);

            } else {
                category.setBackgroundColor(Color.rgb(238, 238, 238));
                category.setTextColor(Color.rgb(51, 51, 51));
            }
        }

        searchBar.setText("");
    }

    private void setupNavigation() {

        findViewById(R.id.navDiscover).setOnClickListener(v ->
                Toast.makeText(this,
                        "Discover",
                        Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.navSaved).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SavedActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.navJobs).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JobsActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.navProfile).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("MainActivity", "onStart: Activity is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("MainActivity", "onResume: Activity is active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("MainActivity", "onPause: Activity is losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("MainActivity", "onStop: Activity is no longer visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("MainActivity", "onDestroy: Activity is being destroyed");
    }
}