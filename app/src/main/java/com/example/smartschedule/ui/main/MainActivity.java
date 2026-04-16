package com.example.smartschedule.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartschedule.R;
import com.example.smartschedule.ui.add.AddScheduleActivity;
import com.example.smartschedule.ui.query.QueryScheduleActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private MainViewModel viewModel;
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new MainViewModel(getApplicationContext());
        statusText = findViewById(R.id.statusText);
        Button addButton = findViewById(R.id.addButton);
        Button queryButton = findViewById(R.id.queryButton);

        addButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddScheduleActivity.class)));
        queryButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, QueryScheduleActivity.class)));

        int count = viewModel.loadSchedules().size();
        refreshStatus(count);

        // 首次演示数据：可删除
        if (count == 0) {
            long inOneMinute = Calendar.getInstance().getTimeInMillis() + 60_000;
            viewModel.createSchedule("示例日程：学习 Android", "这是一个自动创建的提醒",
                    "学习", "手机", inOneMinute, 1);
            refreshStatus(viewModel.loadSchedules().size());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStatus(viewModel.loadSchedules().size());
    }

    private void refreshStatus(int count) {
        if (count == 0) {
            statusText.setText(R.string.status_empty);
        } else {
            statusText.setText(getString(R.string.status_template, count));
        }
    }
}
