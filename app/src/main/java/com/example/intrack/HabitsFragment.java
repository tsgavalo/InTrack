package com.example.intrack;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import android.content.Context;
import android.content.SharedPreferences;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HabitsFragment extends Fragment {

    private RecyclerView recyclerView;
    private HabitAdapter adapter;
    private View addHabitButton;
    private List<Habit> habits;
    private SharedPreferences prefs;
    private Gson gson;

    private static final String PREFS_NAME = "habits_prefs";
    private static final String KEY_HABITS = "habits";
    public static HabitsFragment newInstance(int tabIndex, List<Habit> habitsList) {
        HabitsFragment fragment = new HabitsFragment();
        Bundle args = new Bundle();

        args.putInt("tab_index", tabIndex);
        // Convert List<Habit> to ArrayList for serialization
        args.putSerializable("habits_list", new ArrayList<>(habitsList));

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflate the layout
        View view = inflater.inflate(R.layout.fragment_habits, container, false);

        // 2. Initialize Views (Using the NEW button ID, not the old FAB)
        recyclerView = view.findViewById(R.id.habitRecyclerView);
        View addHabitButton = view.findViewById(R.id.addHabitButton); // Changed from FAB to Button

        // 3. Setup Storage and Data
        prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
        loadHabits();

        // 4. Setup Adapter
        adapter = new HabitAdapter(habits, habit -> {
            saveHabits();
            updateHabits();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        // 5. Setup Listeners
        if (addHabitButton != null) {
            addHabitButton.setOnClickListener(v -> showAddHabitDialog());
        }

        return view;
    }

    private void loadHabits() {
        String json = prefs.getString(KEY_HABITS, null);
        if (json == null) habits = new ArrayList<>();
        else {
            Type type = new TypeToken<List<Habit>>() {}.getType();
            habits = gson.fromJson(json, type);
        }
    }

    private void saveHabits() {
        String json = gson.toJson(habits);
        prefs.edit().putString(KEY_HABITS, json).apply();
    }

    private void showAddHabitDialog() {
        // Create the custom dialog
        HabitDialog dialog = new HabitDialog();

        // Set a listener so we know when the user clicks "Create"
        dialog.setOnHabitCreatedListener(newHabit -> {
            habits.add(newHabit);
            saveHabits();
            adapter.notifyDataSetChanged();
        });

        // Show it
        dialog.show(getChildFragmentManager(), "HabitDialog");
    }
    public void updateHabits() {
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
