package com.example.mobileapplicationproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Toast;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.navDiscover).setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navSaved).setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, SavedActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navJobs).setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, JobsActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navProfile).setOnClickListener(v ->
                Toast.makeText(this, "You're already on Profile!", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("ProfileActivity", "onStart: Activity is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("ProfileActivity", "onResume: Activity is active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("ProfileActivity", "onPause: Activity is losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("ProfileActivity", "onStop: Activity is no longer visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("ProfileActivity", "onDestroy: Activity is being destroyed");
    }
}