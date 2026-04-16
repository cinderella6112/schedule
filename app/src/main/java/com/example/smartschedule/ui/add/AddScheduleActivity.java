package com.example.smartschedule.ui.add;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartschedule.R;
import com.example.smartschedule.ui.main.MainViewModel;
import com.example.smartschedule.ui.query.QueryScheduleActivity;

import java.text.DateFormat;
import java.util.Calendar;

public class AddScheduleActivity extends AppCompatActivity {
    private final Calendar selectedDateTime = Calendar.getInstance();
    private MainViewModel viewModel;
    private EditText titleInput;
    private EditText notesInput;
    private EditText categoryInput;
    private EditText locationInput;
    private EditText priorityInput;
    private TextView selectedTimeText;
    private boolean hasSelectedTime = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_schedule);

        viewModel = new MainViewModel(getApplicationContext());
        titleInput = findViewById(R.id.titleInput);
        notesInput = findViewById(R.id.notesInput);
        categoryInput = findViewById(R.id.categoryInput);
        locationInput = findViewById(R.id.locationInput);
        priorityInput = findViewById(R.id.priorityInput);
        selectedTimeText = findViewById(R.id.selectedTimeText);
        Button pickTimeButton = findViewById(R.id.pickTimeButton);
        Button saveButton = findViewById(R.id.saveButton);
        Button viewSchedulesButton = findViewById(R.id.viewSchedulesButton);

        pickTimeButton.setOnClickListener(v -> showDateTimePicker());
        saveButton.setOnClickListener(v -> saveSchedule());
        viewSchedulesButton.setOnClickListener(v -> openQueryPage());
    }

    private void showDateTimePicker() {
        Calendar now = Calendar.getInstance();
        new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDateTime.set(Calendar.YEAR, year);
                    selectedDateTime.set(Calendar.MONTH, month);
                    selectedDateTime.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    new TimePickerDialog(
                            AddScheduleActivity.this,
                            (timeView, hourOfDay, minute) -> {
                                selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                                selectedDateTime.set(Calendar.MINUTE, minute);
                                selectedDateTime.set(Calendar.SECOND, 0);
                                selectedDateTime.set(Calendar.MILLISECOND, 0);
                                hasSelectedTime = true;
                                selectedTimeText.setText(getString(
                                        R.string.selected_time,
                                        DateFormat.getDateTimeInstance().format(selectedDateTime.getTime())
                                ));
                            },
                            now.get(Calendar.HOUR_OF_DAY),
                            now.get(Calendar.MINUTE),
                            true
                    ).show();
                },
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH),
                now.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void saveSchedule() {
        String title = titleInput.getText().toString().trim();
        if (TextUtils.isEmpty(title)) {
            titleInput.setError(getString(R.string.title_required));
            return;
        }
        if (!hasSelectedTime) {
            Toast.makeText(this, R.string.time_required, Toast.LENGTH_SHORT).show();
            return;
        }

        String notes = notesInput.getText().toString().trim();
        String category = categoryInput.getText().toString().trim();
        String location = locationInput.getText().toString().trim();
        int priority = parsePriority(priorityInput.getText().toString().trim());

        long id = viewModel.createSchedule(
                title,
                notes,
                category,
                location,
                selectedDateTime.getTimeInMillis(),
                priority
        );
        if (id > 0) {
            Toast.makeText(this, R.string.save_success, Toast.LENGTH_SHORT).show();
            openQueryPage();
            finish();
        }
    }

    private int parsePriority(String rawValue) {
        if (TextUtils.isEmpty(rawValue)) {
            return 0;
        }
        try {
            return Integer.parseInt(rawValue);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void openQueryPage() {
        startActivity(new Intent(this, QueryScheduleActivity.class));
    }
}
