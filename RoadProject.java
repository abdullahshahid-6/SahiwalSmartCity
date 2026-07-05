package com.example.sahiwal.models;

// RoadProject — BaseEntity extend kar raha hai
public class RoadProject extends BaseEntity {

    private String location;
    private String contractor;
    private double budgetLakh;
    private int    progress;
    private String startDate;
    private String deadline;

    public RoadProject(String projectName, String location, String contractor,
                       double budgetLakh, String startDate, String deadline) {

        // Parent constructor — name=projectName, status=In Progress
        super(projectName, "In Progress");

        this.location   = location;
        this.contractor = contractor;
        this.budgetLakh = budgetLakh;
        this.startDate  = startDate;
        this.deadline   = deadline;
        this.progress   = 0;
    }

    // Getters
    public String getProjectName() { return getName(); } // parent se
    public String getLocation()    { return location; }
    public String getContractor()  { return contractor; }
    public double getBudgetLakh()  { return budgetLakh; }
    public int    getProgress()    { return progress; }
    public String getStartDate()   { return startDate; }
    public String getDeadline()    { return deadline; }

    // Setters
    public void setProgress(int progress) {
        this.progress = progress;
        if (progress >= 100) setStatus("Completed ✅");
    }
    public void setContractor(String contractor) { this.contractor = contractor; }
    public void setBudgetLakh(double budgetLakh) { this.budgetLakh = budgetLakh; }

    // Polymorphism — apna summary
    @Override
    public String getSummary() {
        return "Project: " + getName() +
                " | Location: " + location +
                " | Progress: " + progress + "%" +
                " | Status: " + getStatus();
    }
}