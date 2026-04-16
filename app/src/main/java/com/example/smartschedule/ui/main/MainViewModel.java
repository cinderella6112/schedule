package com.example.smartschedule.ui.main;

import android.content.Context;

import androidx.lifecycle.ViewModel;

import com.example.smartschedule.data.model.ScheduleItem;
import com.example.smartschedule.data.repository.ScheduleRepository;
import com.example.smartschedule.reminder.ReminderScheduler;

import java.util.List;

public class MainViewModel extends ViewModel {
    private final ScheduleRepository repository;
    private final ReminderScheduler reminderScheduler;

    public MainViewModel(Context context) {
        repository = new ScheduleRepository(context);
        reminderScheduler = new ReminderScheduler(context);
    }

    public List<ScheduleItem> loadSchedules() {
        return repository.getAll();
    }

    public long createSchedule(String title, String notes, String category, String location,
                               long triggerAtMillis, int priority) {
        ScheduleItem item = new ScheduleItem(0, title, notes, category, location, triggerAtMillis, priority, false);
        long id = repository.insert(item);
        if (id > 0) {
            reminderScheduler.schedule(id, title, triggerAtMillis);
        }
        return id;
    }

    public void setCompleted(ScheduleItem item, boolean completed) {
        repository.updateCompleted(item.getId(), completed);
        item.setCompleted(completed);
        if (completed) {
            reminderScheduler.cancel(item.getId());
        } else {
            reminderScheduler.schedule(item.getId(), item.getTitle(), item.getTriggerAtMillis());
        }
    }

    public void deleteSchedule(ScheduleItem item) {
        repository.deleteById(item.getId());
        reminderScheduler.cancel(item.getId());
    }
}
