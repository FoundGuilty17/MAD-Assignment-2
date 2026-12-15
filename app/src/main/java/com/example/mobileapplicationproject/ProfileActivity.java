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
}