package com.example.vehicle_scheduler.service;

import com.example.vehicle_scheduler.model.VehicleTask;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SchedulerService {

    public Map<String, Object> optimize(List<VehicleTask> tasks, int maxHours) {

        int n = tasks.size();
        int[][] dp = new int[n + 1][maxHours + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            VehicleTask t = tasks.get(i - 1);
            for (int w = 0; w <= maxHours; w++) {
                if (t.getDuration() <= w) {
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            t.getImpact() + dp[i - 1][w - t.getDuration()]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Backtrack to find selected tasks
        List<VehicleTask> selected = new ArrayList<>();
        int w = maxHours;

        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                VehicleTask t = tasks.get(i - 1);
                selected.add(t);
                w -= t.getDuration();
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("maxImpact", dp[n][maxHours]);
        result.put("selectedTasks", selected);

        return result;
    }
}