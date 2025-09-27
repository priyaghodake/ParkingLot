package org.example.strategies;

import org.example.model.ParkingTicket;

public interface PaymentStrategy {
    double calculateFees(ParkingTicket parkingTicket);
}

