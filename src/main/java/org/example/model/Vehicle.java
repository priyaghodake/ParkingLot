package org.example.model;

import org.example.enums.VehicleType;

public class Vehicle {
    private final String licensePlate;
    private final VehicleType type;
    private final Driver driver;

    public Vehicle(String licensePlate, VehicleType type, Driver driver) {
        this.licensePlate = licensePlate;
        this.type = type;
        this.driver = driver;
    }

    public VehicleType getType() {
        return type;
    }

    public Driver getDriver() {
        return driver;
    }

}
