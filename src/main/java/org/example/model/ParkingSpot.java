package org.example.model;

import org.example.enums.VehicleType;
import org.example.policies.ReservationPolicy;

public class ParkingSpot {
    private final String id;
    private final VehicleType type;
    private boolean isAvailable;
    private final ReservationPolicy reservationPolicy;

    public ParkingSpot(String id, VehicleType type, ReservationPolicy reservationPolicy) {
        this.id = id;
        this.type = type;
        this.isAvailable = true;
        this.reservationPolicy = reservationPolicy;
    }

    public String getId() {
        return id;
    }

    public boolean canPark(Vehicle vehicle){
        return isAvailable && vehicle.getType()==type && reservationPolicy.canPark(vehicle);
    }

    public void occupy(){
        isAvailable = false;
    }

    public void free(){
        isAvailable = true;
    }
}
