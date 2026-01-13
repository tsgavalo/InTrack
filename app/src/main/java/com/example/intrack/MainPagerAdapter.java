package com.example.intrack;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MainPagerAdapter extends FragmentStateAdapter {

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new TaskFragment(); // The Manager fragment
        } else {
            return new HabitsFragment(); // Ensure this class exists!
        }
    }

    @Override
    public int getItemCount() {
        return 3; // Number of items in your bottom_navigation_menu.xml
    }
}