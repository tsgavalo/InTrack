package com.example.intrack;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskListFragment extends Fragment {

    private static final String ARG_TASK_TYPE = "task_type";
    private List<Task> tasks;
    private int taskType;
    private RecyclerView recyclerView;
    private TextView emptyView;
    private TaskAdapter adapter;

    public static TaskListFragment newInstance(int taskType, List<Task> tasks) {
        TaskListFragment fragment = new TaskListFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_TASK_TYPE, taskType);
        fragment.setArguments(args);
        fragment.tasks = tasks; // Pass the list
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            taskType = getArguments().getInt(ARG_TASK_TYPE);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Use your list XML layout
        View view = inflater.inflate(R.layout.fragment_task_list, container, false);
        recyclerView = view.findViewById(R.id.taskRecyclerView);
        emptyView = view.findViewById(R.id.emptyView);

        setupRecyclerView();
        updateEmptyView();
        return view;
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Use 'tasks' (the list passed into this fragment)
        adapter = new TaskAdapter(tasks, new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskClick(Task task) {
                // Handle card click if needed
            }

            @Override
            public void onTaskToggle(Task task) {
                // We need to tell the Parent Fragment (TaskFragment) that a task moved
                if (getParentFragment() instanceof TaskFragment) {
                    ((TaskFragment) getParentFragment()).onTaskStatusChanged(task, !task.isCompleted());
                }
            }
        });
        recyclerView.setAdapter(adapter);
    }
    public void updateTasks(List<Task> newTasks) {
        this.tasks = newTasks; // Update our local list reference
        if (adapter != null) {
            // You might need a method in TaskAdapter to update its internal list,
            // but for now, notifyDataSetChanged will work if the reference is the same.
            adapter.notifyDataSetChanged();
            updateEmptyView();
        }
    }

    private void updateEmptyView() {
        if (tasks == null || tasks.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }
    }
}