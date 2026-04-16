package com.example.smartschedule.data.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.smartschedule.data.db.ScheduleDbHelper;
import com.example.smartschedule.data.model.ScheduleItem;

import java.util.ArrayList;
import java.util.List;

public class ScheduleRepository {
    private final ScheduleDbHelper dbHelper;

    public ScheduleRepository(Context context) {
        this.dbHelper = new ScheduleDbHelper(context.getApplicationContext());
    }

    public long insert(ScheduleItem item) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ScheduleDbHelper.COL_TITLE, item.getTitle());
        values.put(ScheduleDbHelper.COL_NOTES, item.getNotes());
        values.put(ScheduleDbHelper.COL_CATEGORY, item.getCategory());
        values.put(ScheduleDbHelper.COL_LOCATION, item.getLocation());
        values.put(ScheduleDbHelper.COL_TRIGGER_AT, item.getTriggerAtMillis());
        values.put(ScheduleDbHelper.COL_PRIORITY, item.getPriority());
        values.put(ScheduleDbHelper.COL_COMPLETED, item.isCompleted() ? 1 : 0);
        return db.insert(ScheduleDbHelper.TABLE_SCHEDULE, null, values);
    }

    public List<ScheduleItem> getAll() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<ScheduleItem> result = new ArrayList<>();
        Cursor cursor = db.query(
                ScheduleDbHelper.TABLE_SCHEDULE,
                null,
                null,
                null,
                null,
                null,
                ScheduleDbHelper.COL_TRIGGER_AT + " ASC"
        );
        try {
            while (cursor.moveToNext()) {
                result.add(mapCursor(cursor));
            }
        } finally {
            cursor.close();
        }
        return result;
    }

    public int updateCompleted(long id, boolean completed) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ScheduleDbHelper.COL_COMPLETED, completed ? 1 : 0);
        return db.update(
                ScheduleDbHelper.TABLE_SCHEDULE,
                values,
                ScheduleDbHelper.COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );
    }

    public int deleteById(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete(
                ScheduleDbHelper.TABLE_SCHEDULE,
                ScheduleDbHelper.COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );
    }

    private ScheduleItem mapCursor(Cursor cursor) {
        long id = cursor.getLong(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_ID));
        String title = cursor.getString(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_TITLE));
        String notes = cursor.getString(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_NOTES));
        String category = cursor.getString(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_CATEGORY));
        String location = cursor.getString(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_LOCATION));
        long triggerAt = cursor.getLong(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_TRIGGER_AT));
        int priority = cursor.getInt(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_PRIORITY));
        boolean completed = cursor.getInt(cursor.getColumnIndexOrThrow(ScheduleDbHelper.COL_COMPLETED)) == 1;
        return new ScheduleItem(id, title, notes, category, location, triggerAt, priority, completed);
    }
}
