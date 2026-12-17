package com.example.mobileapplicationproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Toast;

public class JobsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_jobs);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.navDiscover).setOnClickListener(v -> {
            startActivity(new Intent(JobsActivity.this, MainActivity.class));
            finish();
        });

        findViewById(R.id.navSaved).setOnClickListener(v -> {
            startActivity(new Intent(JobsActivity.this, SavedActivity.class));
            finish();
        });

        findViewById(R.id.navJobs).setOnClickListener(v ->
                Toast.makeText(this, "You're already on Jobs!",
                        Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.navProfile).setOnClickListener(v -> {
            Intent intent = new Intent(JobsActivity.this, ProfileActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.applyJob1).setOnClickListener(v ->
                Toast.makeText(this, "You selected Part-Time Service Crew!",
                        Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.applyJob2).setOnClickListener(v ->
                Toast.makeText(this, "You selected Part-Time Kitchen Helper!",
                        Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.applyJob3).setOnClickListener(v ->
                Toast.makeText(this, "You selected Part-Time Cashier!",
                        Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.applyJob4).setOnClickListener(v ->
                Toast.makeText(this, "You selected Food Delivery Assistant!",
                        Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    protected void onStart() {
        super.onStart();
        android.util.Log.d("JobsActivity", "onStart: Activity is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.util.Log.d("JobsActivity", "onResume: Activity is active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        android.util.Log.d("JobsActivity", "onPause: Activity is losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        android.util.Log.d("JobsActivity", "onStop: Activity is no longer visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        android.util.Log.d("JobsActivity", "onDestroy: Activity is being destroyed");
    }
}