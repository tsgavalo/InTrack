package com.example.intrack;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class HabitPagerAdapter extends FragmentStateAdapter {

    private final List<Habit> activeHabits;
    private final List<Habit> completedHabits;

    // Fragments for ViewPager
    private final List<HabitsFragment> fragments = new ArrayList<>();

    public HabitPagerAdapter(@NonNull FragmentActivity fragmentActivity,
                             List<Habit> activeHabits,
                             List<Habit> completedHabits) {
        super(fragmentActivity);
        this.activeHabits = activeHabits;
        this.completedHabits = completedHabits;

        // Create two fragments: one for active habits, one for completed habits
        fragments.add(HabitsFragment.newInstance(0, activeHabits));
        fragments.add(HabitsFragment.newInstance(1, completedHabits));
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Return fragment for the given tab
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        // Number of tabs (Active / Completed)
        return fragments.size();
    }

    @Override
    public long getItemId(int position) {
        // Unique ID for fragment
        return fragments.get(position).hashCode();
    }

    @Override
    public boolean containsItem(long itemId) {
        for (HabitsFragment fragment : fragments) {
            if (fragment.hashCode() == itemId) return true;
        }
        return false;
    }

    //Refresh fragments when habit data changes
    public void refreshFragments() {
        notifyDataSetChanged();
        for (HabitsFragment fragment : fragments) {
            fragment.updateHabits();
        }
    }
}
