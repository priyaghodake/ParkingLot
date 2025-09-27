package org.example.strategies;

import org.example.model.ParkingTicket;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeBasedPaymentStrategy implements PaymentStrategy {
    public final double ratePerHour;

    public TimeBasedPaymentStrategy(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculateFees(ParkingTicket parkingTicket) {
        LocalDateTime entryTime = parkingTicket.getEntryTime();
        LocalDateTime exitTime = parkingTicket.getExitTime();

        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        long hours = (long) Math.ceil(minutes / 60.0);

        return hours * ratePerHour;
    }
}
