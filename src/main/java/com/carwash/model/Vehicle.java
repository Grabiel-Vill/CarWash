package com.carwash.model;

public class Vehicle {
    private int id;
    private String plate;
    private String ownerName;
    private String phone;

    public Vehicle() {}

    public Vehicle(int id, String plate, String ownerName, String phone) {
        this.id = id;
        this.plate = plate;
        this.ownerName = ownerName;
        this.phone = phone;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return plate + (ownerName != null ? " - " + ownerName : "");
    }
}
