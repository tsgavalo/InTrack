package com.example.intrack;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class HabitDialog extends DialogFragment {

    // Interface to notify when a new habit is created
    public interface OnHabitCreatedListener {
        void onCreated(Habit habit);
    }

    private OnHabitCreatedListener listener;

    // Set the listener for habit creation events
    public void setOnHabitCreatedListener(OnHabitCreatedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the dialog layout
        View view = inflater.inflate(R.layout.dialog_create_habit, container, false);

        // Link all fields
        EditText nameInput = view.findViewById(R.id.habitNameInput);
        EditText freqInput = view.findViewById(R.id.freqInput);
        EditText goalInput = view.findViewById(R.id.goalInput);
        EditText dateInput = view.findViewById(R.id.startDateInput); // New

        Button createBtn = view.findViewById(R.id.btnCreate);
        TextView cancelBtn = view.findViewById(R.id.btnCancel);

        // Make date input clickable (opens a DatePickerDialog)
        dateInput.setOnClickListener(v -> {
            // You could implement a DatePickerDialog here
            // For now, it defaults to Today
        });

        // Handle creation button click
        createBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String freq = freqInput.getText().toString().trim();
            String goalStr = goalInput.getText().toString().trim();

            // Validate input fields
            if (!name.isEmpty() && !freq.isEmpty() && !goalStr.isEmpty()) {
                int goal = Integer.parseInt(goalStr);
                // Creating the habit with Current Time as start date
                Habit habit = new Habit(name, freq, goal, System.currentTimeMillis());

                if (listener != null) listener.onCreated(habit);// Notify listener
                dismiss(); // Close dialog
            }
        });

        cancelBtn.setOnClickListener(v -> dismiss());


        dateInput.setFocusable(false);
        dateInput.setClickable(true);

        dateInput.setOnClickListener(v -> {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            int year = cal.get(java.util.Calendar.YEAR);
            int month = cal.get(java.util.Calendar.MONTH);
            int day = cal.get(java.util.Calendar.DAY_OF_MONTH);

            // Show date picker dialog
            android.app.DatePickerDialog picker = new android.app.DatePickerDialog(getContext(),
                    (view1, year1, monthOfYear, dayOfMonth) -> {
                        // Format to MM/DD/YYYY to match your target design
                        String selectedDate = String.format("%02d/%02d/%d", monthOfYear + 1, dayOfMonth, year1);
                        dateInput.setText(selectedDate);
                    }, year, month, day);
            picker.show();
        });

        return view;
    }
    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            int width = (int) (getResources().getDisplayMetrics().widthPixels * 0.90);
            int height = ViewGroup.LayoutParams.WRAP_CONTENT;
            getDialog().getWindow().setLayout(width, height);
        }
    }

}