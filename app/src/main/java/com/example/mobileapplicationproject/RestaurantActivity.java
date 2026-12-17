
package com.example.mobileapplicationproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.core.view.WindowCompat;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.RatingBar;

import androidx.appcompat.app.AppCompatActivity;

public class RestaurantActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private TextView restaurantName;
    private android.widget.ImageView restaurantImage;
    private EditText reviewInput;
    private Button submitReviewButton;
    private LinearLayout reviewsContainer;
    private String currentRestaurantName;
    private RatingBar reviewRatingBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        setContentView(R.layout.activity_restaurant);

        databaseHelper = new DatabaseHelper(this);
        reviewsContainer = findViewById(R.id.reviewsContainer);
        currentRestaurantName = getIntent().getStringExtra("RESTAURANT_NAME");
        restaurantImage = findViewById(R.id.restaurantImage);

        Button saveShopButton = findViewById(R.id.saveShopButton);

        saveShopButton.setOnClickListener(v -> saveShop());

        restaurantName = findViewById(R.id.restaurantName);
        reviewInput = findViewById(R.id.reviewInput);
        reviewRatingBar = findViewById(R.id.reviewRatingBar);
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

        String name = currentRestaurantName;

        if (name != null) {
            restaurantName.setText(name);

            if (name.equals("Nasi Lemak Corner")) {
                restaurantImage.setImageResource(R.drawable.nasi_lemak_shop);

            } else if (name.equals("Warung Siswa")) {
                restaurantImage.setImageResource(R.drawable.warung_siswa);

            } else if (name.equals("Mamak Express")) {
                restaurantImage.setImageResource(R.drawable.mamak_express);

            } else if (name.equals("Teh Tarik Stop")) {
                restaurantImage.setImageResource(R.drawable.teh_tarik_stop);
            }

            TextView meal1 = findViewById(R.id.meal1);
            TextView meal2 = findViewById(R.id.meal2);
            TextView meal3 = findViewById(R.id.meal3);

            if (name.equals("Teh Tarik Stop")) {
                meal1.setText("Teh Tarik - RM2.00");
                meal2.setText("Iced Milo - RM3.50");
                meal3.setText("Nescafe - RM2.50");

            } else if (name.equals("Warung Siswa")) {
                meal1.setText("Nasi Goreng - RM5.00");
                meal2.setText("Mee Goreng - RM5.50");
                meal3.setText("Ayam Goreng - RM7.00");

            } else if (name.equals("Mamak Express")) {
                meal1.setText("Roti Canai - RM2.00");
                meal2.setText("Maggi Goreng - RM6.00");
                meal3.setText("Roti Telur - RM3.50");
            }
        }

        submitReviewButton.setOnClickListener(v -> {

            String review = reviewInput.getText().toString().trim();
            int rating = (int) reviewRatingBar.getRating();

            if (review.isEmpty()) {
                reviewInput.setError("Please enter your review");
                return;
            }

            boolean success = databaseHelper.addReview(
                    currentRestaurantName,
                    review,
                    rating
            );

            if (success) {
                Toast.makeText(this,
                        "Review submitted successfully!",
                        Toast.LENGTH_SHORT).show();

                reviewRatingBar.setRating(5);
                displayReviews();

            } else {
                Toast.makeText(this,
                        "Failed to submit review.",
                        Toast.LENGTH_SHORT).show();
            }
        });
        displayReviews();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());

    }

    private LinearLayout createEditReviewLayout(EditText editInput, RatingBar editRatingBar) {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 10, 40, 10);

        layout.addView(editRatingBar, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        layout.addView(editInput);

        return layout;
    }

    private void editReview(int reviewId, String oldReview, int oldRating) {

        EditText editInput = new EditText(this);
        editInput.setText(oldReview);
        editInput.setSelection(oldReview.length());
        editInput.setHint("Edit your review");
        RatingBar editRatingBar = new RatingBar(this, null, android.R.attr.ratingBarStyle);
        editRatingBar.setNumStars(5);
        editRatingBar.setMax(5);
        editRatingBar.setStepSize(1);
        editRatingBar.setRating(oldRating);
        editRatingBar.setIsIndicator(false);
        editRatingBar.setProgressTintList(
                android.content.res.ColorStateList.valueOf(0xFFFFC107)
        );
        editRatingBar.setSecondaryProgressTintList(
                android.content.res.ColorStateList.valueOf(0xFFFFE082)
        );

        new android.app.AlertDialog.Builder(this)
                .setTitle("Edit Review")
                .setView(createEditReviewLayout(editInput, editRatingBar))
                .setPositiveButton("Save", (dialog, which) -> {

                    String newReview = editInput.getText().toString().trim();

                    if (newReview.isEmpty()) {
                        Toast.makeText(this,
                                "Review cannot be empty!",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    boolean success = databaseHelper.updateReview(
                            reviewId,
                            newReview,
                            (int) editRatingBar.getRating()
                    );

                    if (success) {
                        Toast.makeText(this,
                                "Review updated!",
                                Toast.LENGTH_SHORT).show();

                        displayReviews();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteReview(int reviewId) {

        new android.app.AlertDialog.Builder(this)
                .setTitle("Delete Review")
                .setMessage("Are you sure you want to delete this review?")
                .setPositiveButton("Delete", (dialog, which) -> {

                    boolean success = databaseHelper.deleteReview(reviewId);

                    if (success) {
                        Toast.makeText(this,
                                "Review deleted!",
                                Toast.LENGTH_SHORT).show();

                        displayReviews();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void saveShop() {

        String restaurantName = getIntent().getStringExtra("RESTAURANT_NAME");

        boolean success = databaseHelper.addShop(restaurantName);

        if (success) {
            Toast.makeText(this, "Restaurant saved successfully!",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Restaurant already saved!",
                    Toast.LENGTH_SHORT).show();
        }
    }


    private void displayReviews() {

        reviewsContainer.removeAllViews();

        Cursor cursor = databaseHelper.getReviews(currentRestaurantName);

        if (cursor != null) {

            if (cursor.getCount() == 0) {
                TextView emptyMessage = new TextView(this);
                emptyMessage.setText("No reviews yet. Be the first to review!");
                emptyMessage.setTextColor(0xFF777777);
                emptyMessage.setPadding(12, 12, 12, 12);

                reviewsContainer.addView(emptyMessage);
            }

            while (cursor.moveToNext()) {

                int reviewId = cursor.getInt(
                        cursor.getColumnIndexOrThrow("review_id")
                );

                String review = cursor.getString(
                        cursor.getColumnIndexOrThrow("review_text")
                );

                String date = cursor.getString(
                        cursor.getColumnIndexOrThrow("review_date")
                );

                int rating = cursor.getInt(
                        cursor.getColumnIndexOrThrow("review_rating")
                );

                LinearLayout reviewCard = new LinearLayout(this);
                reviewCard.setOrientation(LinearLayout.VERTICAL);
                reviewCard.setPadding(24, 24, 24, 24);
                reviewCard.setBackgroundColor(0xFFF5F5F5);

                TextView reviewText = new TextView(this);
                String stars = "";

                for (int i = 0; i < rating; i++) {
                    stars += "★ ";
                }

                for (int i = rating; i < 5; i++) {
                    stars += "☆ ";
                }

                reviewText.setText(stars + "\n" + review + "\n" + date);
                reviewText.setTextColor(0xFF444444);
                reviewText.setTextSize(13);

                reviewCard.addView(reviewText);

                LinearLayout buttonRow = new LinearLayout(this);
                buttonRow.setOrientation(LinearLayout.HORIZONTAL);

                Button editButton = new Button(this);
                editButton.setText("Edit");
                editButton.setTextColor(0xFFFFFFFF);
                editButton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(0xFF000000)
                );

                Button deleteButton = new Button(this);
                deleteButton.setText("Delete");
                deleteButton.setTextColor(0xFFFFFFFF);
                deleteButton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(0xFF000000)
                );

                LinearLayout.LayoutParams buttonParams =
                        new LinearLayout.LayoutParams(
                                0,
                                LinearLayout.LayoutParams.WRAP_CONTENT,
                                1
                        );

                buttonParams.setMargins(4, 8, 4, 0);

                buttonRow.addView(editButton, buttonParams);
                buttonRow.addView(deleteButton, buttonParams);

                reviewCard.addView(buttonRow);

                LinearLayout.LayoutParams cardParams =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                cardParams.bottomMargin = 16;

                reviewsContainer.addView(reviewCard, cardParams);

                editButton.setOnClickListener(v ->
                        editReview(reviewId, review, rating)
                );

                deleteButton.setOnClickListener(v ->
                        deleteReview(reviewId)
                );
            }

            cursor.close();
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

