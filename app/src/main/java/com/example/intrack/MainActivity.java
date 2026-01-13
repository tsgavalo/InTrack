package com.example.intrack;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 mainViewPager; // Container for swipeable pages
    private BottomNavigationView bottomNavigationView; // Bottom navigation menu
    private MainPagerAdapter mainPagerAdapter; // Adapter for managing pages

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize Navigation Shell Views
        mainViewPager = findViewById(R.id.viewPager);
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        // 2. Setup the Page Adapter
        mainPagerAdapter = new MainPagerAdapter(this);
        mainViewPager.setAdapter(mainPagerAdapter);

        // 3. Disable user swiping if you want it to behave like a standard menu
        // mainViewPager.setUserInputEnabled(false);

        // 4. Link Bottom Nav clicks to the ViewPager
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.navigation_tasks) {
                mainViewPager.setCurrentItem(0, false); // false = no smooth scroll
                return true;
            } else if (id == R.id.navigation_habits) {
                mainViewPager.setCurrentItem(1, false);
                return true;
            }
            return false;
        });

        // 5. Link ViewPager swipes back to the Bottom Nav icons
        mainViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (position == 0) bottomNavigationView.setSelectedItemId(R.id.navigation_tasks);
                else if (position == 1) bottomNavigationView.setSelectedItemId(R.id.navigation_habits);
            }
        });
    }
}