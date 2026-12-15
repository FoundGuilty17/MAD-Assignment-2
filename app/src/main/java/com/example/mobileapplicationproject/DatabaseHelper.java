
package com.example.mobileapplicationproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DetectDines.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_SHOPS = "saved_shops";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "shop_name";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_SHOPS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT UNIQUE)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS saved_meals");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHOPS);
        onCreate(db);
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
}
