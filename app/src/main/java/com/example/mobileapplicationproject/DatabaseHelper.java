
package com.example.mobileapplicationproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DetectDines.db";
    private static final int DATABASE_VERSION = 4;

    private static final String TABLE_SHOPS = "saved_shops";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "shop_name";
    private static final String TABLE_REVIEWS = "restaurant_reviews";
    private static final String COLUMN_REVIEW_ID = "review_id";
    private static final String COLUMN_REVIEW_SHOP = "restaurant_name";
    private static final String COLUMN_REVIEW_TEXT = "review_text";
    private static final String COLUMN_REVIEW_DATE = "review_date";
    private static final String COLUMN_REVIEW_RATING = "review_rating";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createShopsTable = "CREATE TABLE " + TABLE_SHOPS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT UNIQUE)";

        db.execSQL(createShopsTable);

        String createReviewsTable = "CREATE TABLE " + TABLE_REVIEWS + " (" +
                COLUMN_REVIEW_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_REVIEW_SHOP + " TEXT, " +
                COLUMN_REVIEW_TEXT + " TEXT, " +
                COLUMN_REVIEW_DATE + " TEXT, " +
                COLUMN_REVIEW_RATING + " INTEGER DEFAULT 5)";

        db.execSQL(createReviewsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        if (oldVersion < 3) {
            String createReviewsTable = "CREATE TABLE " + TABLE_REVIEWS + " (" +
                    COLUMN_REVIEW_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_REVIEW_SHOP + " TEXT, " +
                    COLUMN_REVIEW_TEXT + " TEXT, " +
                    COLUMN_REVIEW_DATE + " TEXT)";

            db.execSQL(createReviewsTable);
        }

        if (oldVersion < 4) {
            db.execSQL("ALTER TABLE " + TABLE_REVIEWS +
                    " ADD COLUMN " + COLUMN_REVIEW_RATING +
                    " INTEGER DEFAULT 5");
        }
    }

    public boolean addShop(String shopName) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, shopName);

        long result = db.insert(TABLE_SHOPS, null, values);

        return result != -1;
    }

    public Cursor getAllShops() {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_SHOPS,
                null,
                null,
                null,
                null,
                null,
                COLUMN_NAME + " ASC"
        );
    }

    public boolean deleteShop(String shopName) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_SHOPS,
                COLUMN_NAME + " = ?",
                new String[]{shopName}
        );

        return result > 0;
    }

    public boolean addReview(String restaurantName, String reviewText, int rating) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_REVIEW_SHOP, restaurantName);
        values.put(COLUMN_REVIEW_TEXT, reviewText);
        values.put(COLUMN_REVIEW_DATE,
                new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));
        values.put(COLUMN_REVIEW_RATING, rating);

        long result = db.insert(TABLE_REVIEWS, null, values);

        return result != -1;
    }

    public Cursor getReviews(String restaurantName) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_REVIEWS,
                null,
                COLUMN_REVIEW_SHOP + " = ?",
                new String[]{restaurantName},
                null,
                null,
                COLUMN_REVIEW_ID + " DESC"
        );
    }

    public boolean updateReview(int reviewId, String newReview, int rating) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_REVIEW_TEXT, newReview);
        values.put(COLUMN_REVIEW_RATING, rating);

        int result = db.update(
                TABLE_REVIEWS,
                values,
                COLUMN_REVIEW_ID + "=?",
                new String[]{String.valueOf(reviewId)}
        );

        return result > 0;
    }

    public boolean deleteReview(int reviewId) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_REVIEWS,
                COLUMN_REVIEW_ID + " = ?",
                new String[]{String.valueOf(reviewId)}
        );

        return result > 0;
    }
}
