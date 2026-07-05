package com.example.sahiwal.models;

// WasteArea — BaseEntity extend kar rahi hai
public class WasteArea extends BaseEntity {

    private String driverName;
    private String vehicleNumber;
    private String schedule;
    private String lastCollection;
    private int    missedCount;

    public WasteArea(String areaName, String driverName,
                     String vehicleNumber, String schedule) {

        // Parent — name=areaName, status=Pending
        super(areaName, "Pending 🟡");

        this.driverName     = driverName;
        this.vehicleNumber  = vehicleNumber;
        this.schedule       = schedule;
        this.lastCollection = "Not yet";
        this.missedCount    = 0;
    }

    // Getters
    public String getAreaName()       { return getName(); } // parent se
    public String getDriverName()     { return driverName; }
    public String getVehicleNumber()  { return vehicleNumber; }
    public String getSchedule()       { return schedule; }
    public String getLastCollection() { return lastCollection; }
    public int    getMissedCount()    { return missedCount; }

    // Setters
    public void setLastCollection(String date) { this.lastCollection = date; }
    public void setDriverName(String name)     { this.driverName = name; }

    // Missed count badhao
    public void incrementMissed() {
        this.missedCount++;
        setStatus("Missed 🔴");
    }

    // Polymorphism — apna summary
    @Override
    public String getSummary() {
        return "Area: " + getName() +
                " | Driver: " + driverName +
                " | Schedule: " + schedule +
                " | Missed: " + missedCount +
                " | Status: " + getStatus();
    }
}