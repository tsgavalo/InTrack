package com.example.intrack;

import java.util.HashMap;
import java.util.Map;

public class Habit {
    private String name;
    private String frequency; // "Daily" or "Weekly"
    private int goal;
    private long startDate; // timestamp in millis
    private Map<Long, Boolean> completionHistory; // key: day timestamp, value: completed

    public Habit(String name, String frequency, int goal, long startDate) {
        this.name = name;
        this.frequency = frequency;
        this.goal = goal;
        this.startDate = startDate;
        this.completionHistory = new HashMap<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public int getGoal() { return goal; }
    public void setGoal(int goal) { this.goal = goal; }

    public long getStartDate() { return startDate; }
    public void setStartDate(long startDate) { this.startDate = startDate; }

    public Map<Long, Boolean> getCompletionHistory() { return completionHistory; }
    public void setCompletionHistory(Map<Long, Boolean> completionHistory) { this.completionHistory = completionHistory; }

    // Mark today as completed
    public void markDoneToday() {
        long today = getDayTimestamp(System.currentTimeMillis());
        completionHistory.put(today, true);
    }

    // Check if completed today
    public boolean isDoneToday() {
        long today = getDayTimestamp(System.currentTimeMillis());
        Boolean done = completionHistory.get(today);
        return done != null && done;
    }

    // Helper: normalize timestamp to start of day
    private long getDayTimestamp(long timeMillis) {
        return timeMillis / (1000 * 60 * 60 * 24); // simple day number
    }

    // Calculate current streak
    public int getCurrentStreak() {
        int streak = 0;
        long today = getDayTimestamp(System.currentTimeMillis());

        while (completionHistory.getOrDefault(today - streak, false)) {
            streak++;
        }
        return streak;
    }

    // Completion % for last N days
    public int getCompletionPercentage(int days) {
        long today = getDayTimestamp(System.currentTimeMillis());
        int completed = 0;
        for (int i = 0; i < days; i++) {
            if (completionHistory.getOrDefault(today - i, false)) completed++;
        }
        return (int)((completed / (float)days) * 100);
    }
}
