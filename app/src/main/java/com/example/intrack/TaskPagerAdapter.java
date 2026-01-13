package com.example.intrack;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class TaskPagerAdapter extends FragmentStateAdapter {

    private final List<Task> activeTasks;
    private final List<Task> completedTasks;
    private final List<TaskListFragment> fragments = new ArrayList<>();

    public TaskPagerAdapter(@NonNull Fragment fragment,
                            List<Task> activeTasks,
                            List<Task> completedTasks) {
        super(fragment);
        this.activeTasks = activeTasks;
        this.completedTasks = completedTasks;

        // Create fragments
        fragments.add(TaskListFragment.newInstance(0, activeTasks));
        fragments.add(TaskListFragment.newInstance(1, completedTasks));
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size(); // 2 tabs
    }

    @Override
    public long getItemId(int position) {
        return fragments.get(position).hashCode();
    }

    @Override
    public boolean containsItem(long itemId) {
        for (TaskListFragment fragment : fragments) {
            if (fragment.hashCode() == itemId) return true;
        }
        return false;
    }

    public void refreshFragments() {
        // We use the 'fragments' list you defined at line 14
        if (fragments.size() >= 2) {
            // Update the Active list (position 0)
            fragments.get(0).updateTasks(activeTasks);

            // Update the Completed list (position 1)
            fragments.get(1).updateTasks(completedTasks);
        }

        // Tell the ViewPager to redraw everything
        notifyDataSetChanged();
    }
}
