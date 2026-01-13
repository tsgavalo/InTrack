package com.example.intrack;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView; // Updated from CheckBox
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final List<Task> tasks; // List of tasks to display
    private final OnTaskClickListener listener;

    // Interface for handling task clicks and toggles
    public interface OnTaskClickListener {

        void onTaskClick(Task task);  // Handle task item click
        void onTaskToggle(Task task); // Handle completion toggle
    }

    public TaskAdapter(List<Task> tasks, OnTaskClickListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.bind(task, listener);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView taskName;
        TextView taskCategory;
        ImageView taskCheckStatus;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            taskName = itemView.findViewById(R.id.taskName);
            taskCategory = itemView.findViewById(R.id.taskCategory);
            taskCheckStatus = itemView.findViewById(R.id.taskCheckStatus);
        }


        public void bind(Task task, OnTaskClickListener listener) {
            taskName.setText(task.getName());
            taskCategory.setText(task.getCategory());

            // Visual feedback: If task is completed, show filled blue circle
            if (task.isCompleted()) {
                taskCheckStatus.setImageResource(R.drawable.ic_check_circle_filled);
                taskCheckStatus.setColorFilter(Color.parseColor("#A5B9C7")); // Dusty Blue
            } else {
                taskCheckStatus.setImageResource(R.drawable.ic_check_circle_outline);
                taskCheckStatus.setColorFilter(Color.parseColor("#DCDCDC")); // Gray
            }

            // THE CLICK BOX LOGIC:
            taskCheckStatus.setOnClickListener(v -> {
                if (listener != null) {
                    // This triggers the move to the "Completed" tab
                    listener.onTaskToggle(task);
                }
            });
        }
    }
}