package com.example.sahiwal.models;

// ─────────────────────────────────────────────
// BASE ENTITY — Parent Class
// ─────────────────────────────────────────────
// Ye saari model classes ki MAAN class hai
// Bus, RoadProject, StreetLight, WasteArea, Property
// sab is class ko EXTEND karengi
//
// Matlab:
// Parent → BaseEntity
// Children → Bus, RoadProject, StreetLight...
//
// Common cheezein yahan hain — har class mein
// alag alag likhne ki zarurat nahi!
// ─────────────────────────────────────────────

public abstract class BaseEntity {

    // ─── Har cheez mein ye fields hote hain ───
    private int id;          // unique number
    private String name;     // naam
    private String status;   // status

    // Static counter — har nayi object ka
    // alag ID automatically milega
    private static int counter = 1;

    // Constructor
    public BaseEntity(String name, String status) {
        this.id     = counter++; // auto ID
        this.name   = name;
        this.status = status;
    }

    // ─── Getters ───
    public int    getId()     { return id; }
    public String getName()   { return name; }
    public String getStatus() { return status; }

    // ─── Setters ───
    public void setName(String name)     { this.name = name; }
    public void setStatus(String status) { this.status = status; }

    // ─── Abstract method ───
    // Har child class ko ye method likhna HOGA
    // apne hisaab se — ye Polymorphism hai!
    public abstract String getSummary();
}