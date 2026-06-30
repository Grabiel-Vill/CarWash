package com.carwash.model;

import java.math.BigDecimal;

public class Service {
    private int id;
    private String name;
    private BigDecimal price;
    private int durationMinutes;

    public Service() {}

    public Service(int id, String name, BigDecimal price, int durationMinutes) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.durationMinutes = durationMinutes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    @Override
    public String toString() {
        return name + " - $" + price;
    }
}
