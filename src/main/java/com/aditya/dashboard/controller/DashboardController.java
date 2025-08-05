package com.aditya.dashboard.controller;

import com.aditya.dashboard.model.DashboardData;
import com.aditya.dashboard.model.Task;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class DashboardController {

    @GetMapping("/api/dashboard")
    public DashboardData getDashboard() {
        // Dummy tasks
        List<Task> tasks = Arrays.asList(
                new Task("Onboard Client A", true),
                new Task("Setup Email Flow for Client B", false),
                new Task("Review Lead Quality for Client C", false)
        );

        // Dummy dashboard data
        DashboardData dashboardData = new DashboardData(
                15,                  // Active Automations
                58,                  // Leads This Week
                "2 hours ago",       // Last Automation Run
                tasks                // Task List
        );

        return dashboardData;
    }
}
