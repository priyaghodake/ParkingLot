package org.example.service;

import org.example.model.*;
import org.example.repository.ParkingTicketDAO;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingLotService {
    private final ParkingLot parkingLot;
    private final ParkingTicketDAO parkingTicketDAO;

    public ParkingLotService(ParkingLot parkingLot, ParkingTicketDAO parkingTicketDAO) {
        this.parkingLot = parkingLot;
        this.parkingTicketDAO = parkingTicketDAO;
    }

    public ParkingTicket allocateSpot(Vehicle vehicle){
        ParkingSpot parkingSpot = parkingLot.getSpotAllocationStrategy().findSpot(vehicle, parkingLot.getFloors());
        if (parkingSpot == null) {
            throw new RuntimeException("No available parking spot for vehicle");
        }
        parkingSpot.occupy();

        String ticketId = UUID.randomUUID().toString();
        ParkingTicket parkingTicket = new ParkingTicket(ticketId, vehicle, parkingSpot, LocalDateTime.now());
        parkingTicketDAO.issueTicket(vehicle.getDriver(), parkingTicket);

        System.out.println("Spot allocated: " + parkingSpot.getId() + " and Ticket issued: " + ticketId + " to driver: " + vehicle.getDriver().getName());
        return parkingTicket;
    }

    public void processPayment(ParkingTicket parkingTicket){
        parkingTicket.setExitTime(LocalDateTime.now());
        double fee = parkingLot.getPaymentStrategy().calculateFees(parkingTicket);

        parkingTicket.getSpot().free();
        parkingTicketDAO.removeTicket(parkingTicket.getVehicle().getDriver());

        System.out.println("Payment processed for Ticket " + parkingTicket.getId() + ": $" + fee);
    }
}
