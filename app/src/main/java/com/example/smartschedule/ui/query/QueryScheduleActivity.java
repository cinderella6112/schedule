package com.example.smartschedule.ui.query;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartschedule.R;
import com.example.smartschedule.data.model.ScheduleItem;
import com.example.smartschedule.ui.add.AddScheduleActivity;
import com.example.smartschedule.ui.main.MainViewModel;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

public class QueryScheduleActivity extends AppCompatActivity {
    private final List<ScheduleItem> schedules = new ArrayList<>();
    private MainViewModel viewModel;
    private ScheduleAdapter adapter;
    private TextView emptyText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_query_schedule);

        viewModel = new MainViewModel(getApplicationContext());
        emptyText = findViewById(R.id.emptyText);
        ListView scheduleListView = findViewById(R.id.scheduleListView);
        Button addScheduleButton = findViewById(R.id.addScheduleButton);
        Button refreshButton = findViewById(R.id.refreshButton);

        adapter = new ScheduleAdapter();
        scheduleListView.setAdapter(adapter);

        addScheduleButton.setOnClickListener(v ->
                startActivity(new Intent(QueryScheduleActivity.this, AddScheduleActivity.class)));
        refreshButton.setOnClickListener(v -> reloadSchedules());
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadSchedules();
    }

    private void reloadSchedules() {
        schedules.clear();
        schedules.addAll(viewModel.loadSchedules());
        emptyText.setVisibility(schedules.isEmpty() ? View.VISIBLE : View.GONE);
        adapter.notifyDataSetChanged();
    }

    private class ScheduleAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return schedules.size();
        }

        @Override
        public Object getItem(int position) {
            return schedules.get(position);
        }

        @Override
        public long getItemId(int position) {
            return schedules.get(position).getId();
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_schedule, parent, false);
                holder = new ViewHolder(convertView);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            ScheduleItem item = schedules.get(position);
            holder.titleText.setText(item.getTitle());
            holder.timeText.setText(getString(
                    R.string.schedule_time,
                    DateFormat.getDateTimeInstance().format(item.getTriggerAtMillis())
            ));
            holder.categoryText.setText(getString(
                    R.string.schedule_category,
                    emptyAsDash(item.getCategory())
            ));
            holder.locationText.setText(getString(
                    R.string.schedule_location,
                    emptyAsDash(item.getLocation())
            ));
            holder.priorityText.setText(getString(R.string.schedule_priority, item.getPriority()));
            holder.notesText.setText(getString(
                    R.string.schedule_notes,
                    emptyAsDash(item.getNotes())
            ));
            holder.statusText.setText(item.isCompleted()
                    ? R.string.schedule_completed
                    : R.string.schedule_pending);
            holder.toggleCompleteButton.setText(item.isCompleted()
                    ? R.string.mark_undone
                    : R.string.mark_done);

            holder.toggleCompleteButton.setOnClickListener(v -> {
                viewModel.setCompleted(item, !item.isCompleted());
                notifyDataSetChanged();
            });
            holder.deleteButton.setOnClickListener(v -> {
                viewModel.deleteSchedule(item);
                schedules.remove(position);
                emptyText.setVisibility(schedules.isEmpty() ? View.VISIBLE : View.GONE);
                notifyDataSetChanged();
            });

            return convertView;
        }

        private String emptyAsDash(String value) {
            return (value == null || value.trim().isEmpty()) ? "-" : value;
        }
    }

    private static class ViewHolder {
        final TextView titleText;
        final TextView timeText;
        final TextView categoryText;
        final TextView locationText;
        final TextView priorityText;
        final TextView notesText;
        final TextView statusText;
        final Button toggleCompleteButton;
        final Button deleteButton;

        ViewHolder(View view) {
            titleText = view.findViewById(R.id.itemTitleText);
            timeText = view.findViewById(R.id.itemTimeText);
            categoryText = view.findViewById(R.id.itemCategoryText);
            locationText = view.findViewById(R.id.itemLocationText);
            priorityText = view.findViewById(R.id.itemPriorityText);
            notesText = view.findViewById(R.id.itemNotesText);
            statusText = view.findViewById(R.id.itemStatusText);
            toggleCompleteButton = view.findViewById(R.id.toggleCompleteButton);
            deleteButton = view.findViewById(R.id.deleteButton);
        }
    }
}
