package org.example.policies;

import org.example.model.Vehicle;

public class DisabledPolicy implements ReservationPolicy {
    @Override
    public boolean canPark(Vehicle vehicle) {
        return vehicle.getDriver()!=null && vehicle.getDriver().isDisabled();
    }
}
