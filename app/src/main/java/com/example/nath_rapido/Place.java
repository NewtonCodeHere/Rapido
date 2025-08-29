package com.example.nath_rapido;

public class Place {
    private String id;
    private String name;
    private String location;
    private String contactNumber;

    // Required empty constructor for Firebase
    public Place() {}

    public Place(String id, String name, String location, String contactNumber) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}