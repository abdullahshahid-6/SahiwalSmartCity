package com.example.sahiwal.models;

// StreetLight — BaseEntity extend kar rahi hai
public class StreetLight extends BaseEntity {

    private String poleNumber;
    private String area;
    private String location;
    private String complaint;
    private String technician;
    private String reportDate;

    public StreetLight(String poleNumber, String area,
                       String location, String complaint, String reportDate) {

        // Parent — name=poleNumber, status=Pending
        super(poleNumber, "Pending 🔴");

        this.poleNumber  = poleNumber;
        this.area        = area;
        this.location    = location;
        this.complaint   = complaint;
        this.reportDate  = reportDate;
        this.technician  = "Not Assigned";
    }

    // Getters
    public String getPoleNumber()  { return poleNumber; }
    public String getArea()        { return area; }
    public String getLocation()    { return location; }
    public String getComplaint()   { return complaint; }
    public String getTechnician()  { return technician; }
    public String getReportDate()  { return reportDate; }

    // Setters
    public void setTechnician(String technician) { this.technician = technician; }

    // Polymorphism — apna summary
    @Override
    public String getSummary() {
        return "Pole: " + poleNumber +
                " | Area: " + area +
                " | Problem: " + complaint +
                " | Status: " + getStatus();
    }
}