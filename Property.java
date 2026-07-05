package com.example.sahiwal.models;

// Property — BaseEntity extend kar rahi hai
public class Property extends BaseEntity {

    private String type;
    private String location;
    private String condition;
    private String worker;
    private String lastMaintained;
    private String request;

    public Property(String propertyName, String type,
                    String location, String condition) {

        // Parent — name=propertyName, status=Open
        super(propertyName, "Open ✅");

        this.type           = type;
        this.location       = location;
        this.condition      = condition;
        this.worker         = "Not Assigned";
        this.lastMaintained = "Not yet";
        this.request        = "None";
    }

    // Getters
    public String getPropertyName()   { return getName(); } // parent se
    public String getType()           { return type; }
    public String getLocation()       { return location; }
    public String getCondition()      { return condition; }
    public String getWorker()         { return worker; }
    public String getLastMaintained() { return lastMaintained; }
    public String getRequest()        { return request; }

    // Setters
    public void setCondition(String condition)  { this.condition = condition; }
    public void setWorker(String worker)        { this.worker = worker; }
    public void setLastMaintained(String date)  { this.lastMaintained = date; }
    public void setRequest(String request)      { this.request = request; }

    // Polymorphism — apna summary
    @Override
    public String getSummary() {
        return "Property: " + getName() +
                " | Type: " + type +
                " | Condition: " + condition +
                " | Status: " + getStatus();
    }
}