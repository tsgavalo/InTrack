package com.example.intrack;

import android.graphics.Color; // Added
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar; // Added
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    // Interface for handling habit toggle events
    public interface OnHabitClickListener {
        void onHabitDoneToggled(Habit habit);
    }

    private final List<Habit> habits;
    private final OnHabitClickListener listener;

    public HabitAdapter(List<Habit> habits, OnHabitClickListener listener) {
        this.habits = habits;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for each habit item
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        Habit habit = habits.get(position);
        holder.bind(habit, listener);// Bind habit data to the item view
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        private final TextView habitName;
        private final TextView habitDetails;
        private final TextView streakChip;
        private final TextView sevenDayChip;
        private final ImageView checkIcon;
        private final ProgressBar progressBar;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            habitName = itemView.findViewById(R.id.habitName);
            habitDetails = itemView.findViewById(R.id.habitDetails);
            streakChip = itemView.findViewById(R.id.streakChip);
            sevenDayChip = itemView.findViewById(R.id.sevenDayChip);
            checkIcon = itemView.findViewById(R.id.habitCheckStatus);
            progressBar = itemView.findViewById(R.id.habitProgressBar);
        }

        // Bind habit data to views and handle click events
        public void bind(Habit habit, OnHabitClickListener listener) {
            habitName.setText(habit.getName());
            // Added null-safety check just in case these strings are null
            habitDetails.setText(habit.getFrequency() + " • " + habit.getGoal());
            streakChip.setText("🔥 " + habit.getCurrentStreak() + " day streak");

            sevenDayChip.setText("7 days: " + (habit.getCompletionPercentage(7) / 14));
            progressBar.setProgress(habit.getCompletionPercentage(30));
            // Update check icon based on today's completion status
            if (habit.isDoneToday()) {
                checkIcon.setImageResource(R.drawable.ic_check_circle_filled);
                checkIcon.setColorFilter(Color.parseColor("#9C27B0"));
            } else {
                checkIcon.setImageResource(R.drawable.ic_check_circle_outline);
                checkIcon.setColorFilter(Color.parseColor("#DCDCDC"));
            }

            // Toggle habit completion when check icon is clicked
            // Ensure it stays INSIDE the bind() method.
            checkIcon.setOnClickListener(v -> {
                if (!habit.isDoneToday()) {
                    habit.markDoneToday();
                }
                if (listener != null) {
                    listener.onHabitDoneToggled(habit);
                }
            });
        }
    }
}