package com.example.sahiwal.models;

// Bus class — BaseEntity ko EXTEND kar rahi hai
// Matlab Bus ek BaseEntity hai (Inheritance!)
public class Bus extends BaseEntity {

    // Bus ke apne extra fields
    private String busNumber;
    private String driverName;
    private int    capacity;
    private String route;
    private String morningTime;
    private String eveningTime;

    // Constructor
    public Bus(String busNumber, String driverName, int capacity,
               String route, String morningTime, String eveningTime) {

        // Parent class ka constructor call karo
        // name = busNumber, status = "Active"
        super(busNumber, "Active");

        this.busNumber   = busNumber;
        this.driverName  = driverName;
        this.capacity    = capacity;
        this.route       = route;
        this.morningTime = morningTime;
        this.eveningTime = eveningTime;
    }

    // Getters
    public String getBusNumber()   { return busNumber; }
    public String getDriverName()  { return driverName; }
    public int    getCapacity()    { return capacity; }
    public String getRoute()       { return route; }
    public String getMorningTime() { return morningTime; }
    public String getEveningTime() { return eveningTime; }

    // Setters
    public void setDriverName(String driverName)   { this.driverName = driverName; }
    public void setCapacity(int capacity)          { this.capacity = capacity; }
    public void setRoute(String route)             { this.route = route; }
    public void setMorningTime(String morningTime) { this.morningTime = morningTime; }
    public void setEveningTime(String eveningTime) { this.eveningTime = eveningTime; }

    // Parent ka abstract method implement karo
    // Ye Polymorphism hai — har class apna summary deti hai
    @Override
    public String getSummary() {
        return "Bus #" + busNumber +
                " | Driver: " + driverName +
                " | Route: " + route +
                " | Status: " + getStatus();
    }
}