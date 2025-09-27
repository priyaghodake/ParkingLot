package org.example.strategies;

import org.example.model.ParkingTicket;

public class FixedPaymentStrategy implements PaymentStrategy {
    private final double fixedRate;

    public FixedPaymentStrategy(double parkingFees) {
        this.fixedRate = parkingFees;
    }

    @Override
    public double calculateFees(ParkingTicket parkingTicket) {
        return fixedRate;
    }
}
