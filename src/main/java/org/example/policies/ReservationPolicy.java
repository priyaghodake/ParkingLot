package org.example.policies;

import org.example.model.Vehicle;

public interface ReservationPolicy {
    boolean canPark(Vehicle vehicle);
}

