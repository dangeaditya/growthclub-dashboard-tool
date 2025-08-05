package com.aditya.dashboard.model;

import java.util.List;

public class DashboardData {
    private int activeAutomations;
    private int leadsThisWeek;
    private String lastAutomationRun;
    private List<Task> taskList;

    public DashboardData(int activeAutomations, int leadsThisWeek, String lastAutomationRun, List<Task> taskList) {
        this.activeAutomations = activeAutomations;
        this.leadsThisWeek = leadsThisWeek;
        this.lastAutomationRun = lastAutomationRun;
        this.taskList = taskList;
    }

    public int getActiveAutomations() {
        return activeAutomations;
    }

    public int getLeadsThisWeek() {
        return leadsThisWeek;
    }

    public String getLastAutomationRun() {
        return lastAutomationRun;
    }

    public List<Task> getTaskList() {
        return taskList;
    }

    public void setActiveAutomations(int activeAutomations) {
        this.activeAutomations = activeAutomations;
    }

    public void setLeadsThisWeek(int leadsThisWeek) {
        this.leadsThisWeek = leadsThisWeek;
    }

    public void setLastAutomationRun(String lastAutomationRun) {
        this.lastAutomationRun = lastAutomationRun;
    }

    public void setTaskList(List<Task> taskList) {
        this.taskList = taskList;
    }
}
