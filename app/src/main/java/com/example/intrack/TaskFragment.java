package com.example.intrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.List;

public class TaskFragment extends Fragment {

    private EditText taskInput;
    private ImageButton addTaskButton;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private FrameLayout noTasksContainer;

    private TaskPagerAdapter pagerAdapter;
    private TaskStorage storage;
    private List<Task> allTasks;
    private List<Task> activeTasks = new ArrayList<>();
    private List<Task> completedTasks = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Use the main tasks page XML (with input and tabs)
        View view = inflater.inflate(R.layout.fragment_task, container, false);

        storage = new TaskStorage(requireContext());

        allTasks = storage.loadTasks();
        separateTasks();

        initViews(view);
        setupViewPager();
        setupListeners();
        updateTaskVisibility();

        return view;
    }

    private void initViews(View view) {
        taskInput = view.findViewById(R.id.taskInput);
        addTaskButton = view.findViewById(R.id.addTaskButton);
        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);
        noTasksContainer = view.findViewById(R.id.noTasksContainer);
    }
    private void setupListeners() {
        // 1. Handle the Add Task button click
        addTaskButton.setOnClickListener(v -> addTask());

        // 2. Handle Tab selection changes
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // When user switches tabs (Active vs Completed), update UI
                updateTaskVisibility();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupViewPager() {
        if (pagerAdapter == null) {
            pagerAdapter = new TaskPagerAdapter(this, activeTasks, completedTasks);
            viewPager.setAdapter(pagerAdapter);

            new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
                tab.setText(position == 0 ? "Active" : "Completed");
            }).attach();
        } else {
            // If it already exists, just refresh it!
            pagerAdapter.refreshFragments();
        }
    }

    private void updateTaskVisibility() {

    }
    public void onTaskStatusChanged(Task task, boolean isCompleted) {
        task.setCompleted(isCompleted);
        separateTasks();
        storage.saveTasks(allTasks);
        // This is the important part!
        if (pagerAdapter != null) {
            pagerAdapter.refreshFragments();
        }
        updateTaskVisibility();
    }

    private void separateTasks() {
        activeTasks.clear();
        completedTasks.clear();

        for (Task t : allTasks) {
            if (t.isCompleted()) {
                completedTasks.add(t);
            } else {
                activeTasks.add(t);
            }
        }
    }
    private void updateTabTitles() {
        // 1. Get the actual Tab objects from the TabLayout
        TabLayout.Tab activeTab = tabLayout.getTabAt(0);
        TabLayout.Tab completedTab = tabLayout.getTabAt(1);

        // 2. If the first tab exists, set its text with the current list size
        if (activeTab != null) {
            activeTab.setText("Active (" + activeTasks.size() + ")");
        }

        // 3. If the second tab exists, set its text with the current list size
        if (completedTab != null) {
            completedTab.setText("Completed (" + completedTasks.size() + ")");
        }
    }
    private void addTask() {
        String taskText = taskInput.getText().toString().trim();

        if (!taskText.isEmpty()) {

            Task newTask = new Task(taskText, false);

            allTasks.add(newTask);
            separateTasks();
            storage.saveTasks(allTasks);

            if (pagerAdapter != null) {
                pagerAdapter.refreshFragments();
            }

            updateTabTitles();
            updateTaskVisibility();
            taskInput.setText("");
        }
    }
}



