package com.example.smartschedule.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ScheduleDbHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "schedule.db";
    public static final int DB_VERSION = 2;

    public static final String TABLE_SCHEDULE = "schedule_items";
    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    public static final String COL_NOTES = "notes";
    public static final String COL_CATEGORY = "category";
    public static final String COL_LOCATION = "location";
    public static final String COL_TRIGGER_AT = "trigger_at";
    public static final String COL_PRIORITY = "priority";
    public static final String COL_COMPLETED = "completed";

    private static final String SQL_CREATE_TABLE = "CREATE TABLE " + TABLE_SCHEDULE + " ("
            + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COL_TITLE + " TEXT NOT NULL, "
            + COL_NOTES + " TEXT, "
            + COL_CATEGORY + " TEXT, "
            + COL_LOCATION + " TEXT, "
            + COL_TRIGGER_AT + " INTEGER NOT NULL, "
            + COL_PRIORITY + " INTEGER DEFAULT 0, "
            + COL_COMPLETED + " INTEGER DEFAULT 0"
            + ");";

    public ScheduleDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCHEDULE);
        onCreate(db);
    }
}
