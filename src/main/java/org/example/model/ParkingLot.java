package org.example.model;

import org.example.strategies.PaymentStrategy;
import org.example.strategies.SpotAllocationStrategy;

import java.util.List;

public class ParkingLot {
    private final List<ParkingFloor> floors;
    private final PaymentStrategy paymentStrategy;
    private final SpotAllocationStrategy spotAllocationStrategy;

    public ParkingLot(List<ParkingFloor> floors, PaymentStrategy paymentStrategy, SpotAllocationStrategy spotAllocationStrategy) {
        this.floors = floors;
        this.paymentStrategy = paymentStrategy;
        this.spotAllocationStrategy = spotAllocationStrategy;
    }

    public List<ParkingFloor> getFloors() {
        return floors;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public SpotAllocationStrategy getSpotAllocationStrategy() {
        return spotAllocationStrategy;
    }
}
