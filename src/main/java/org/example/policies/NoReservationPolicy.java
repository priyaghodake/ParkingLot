package org.example.policies;

import org.example.model.Vehicle;

public class NoReservationPolicy implements ReservationPolicy {
    @Override
    public boolean canPark(Vehicle vehicle) {
        return true;
    }
}
