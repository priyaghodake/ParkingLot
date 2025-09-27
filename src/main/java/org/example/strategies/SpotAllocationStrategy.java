package org.example.strategies;

import org.example.model.ParkingFloor;
import org.example.model.ParkingSpot;
import org.example.model.Vehicle;

import java.util.List;

public interface SpotAllocationStrategy {
    ParkingSpot findSpot(Vehicle vehicle, List<ParkingFloor> parkingFloors);
}

