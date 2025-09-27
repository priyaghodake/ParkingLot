package org.example.strategies;

import org.example.model.ParkingFloor;
import org.example.model.ParkingSpot;
import org.example.model.Vehicle;

import java.util.Comparator;
import java.util.List;

public class NearestSpotAllocationStrategy implements SpotAllocationStrategy {

    @Override
    public ParkingSpot findSpot(Vehicle vehicle, List<ParkingFloor> parkingFloors) {
        parkingFloors.sort(Comparator.comparingInt(ParkingFloor::getFloorNumber));
        for (ParkingFloor parkingFloor : parkingFloors) {
            List<ParkingSpot> parkingSpots = parkingFloor.getAvailableSpots(vehicle);
            if(!parkingSpots.isEmpty()) {
                parkingSpots.sort(Comparator.comparing(ParkingSpot::getId));
                return parkingSpots.get(0);
            }
        }
        return null;
    }
}
