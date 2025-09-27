package org.example;

import org.example.enums.VehicleType;
import org.example.model.*;
import org.example.policies.DisabledPolicy;
import org.example.policies.NoReservationPolicy;
import org.example.policies.SeniorCitizenPolicy;
import org.example.repository.ParkingTicketDAO;
import org.example.service.ParkingLotService;
import org.example.strategies.NearestSpotAllocationStrategy;
import org.example.strategies.TimeBasedPaymentStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Driver Priya = new Driver("Priya", 27, false);
        Driver Nano = new Driver("Nano", 19, false);
        Driver Baba = new Driver("Nitin", 60, false);
        Driver Aai = new Driver("Vandana", 56, false);
        Driver Stephen = new Driver("Stephen", 40, true);

        Vehicle vehicle1 = new Vehicle("ABC123", VehicleType.TWO_WHEELER, Priya);
        Vehicle vehicle2 = new Vehicle("XYZ123", VehicleType.HEAVY_DUTY, Nano);
        Vehicle vehicle3 = new Vehicle("PQR123", VehicleType.FOUR_WHEELER, Baba);
        Vehicle vehicle4 = new Vehicle("DEF123", VehicleType.THREE_WHEELER, Aai);
        Vehicle vehicle5 = new Vehicle("LMN123", VehicleType.FOUR_WHEELER, Stephen);

        List<ParkingFloor> floors = new ArrayList<>();

        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addParkingSpot(new ParkingSpot("F1S1", VehicleType.TWO_WHEELER, new NoReservationPolicy()));
        floor1.addParkingSpot(new ParkingSpot("F1S2", VehicleType.HEAVY_DUTY, new NoReservationPolicy()));
        floor1.addParkingSpot(new ParkingSpot("F1S3", VehicleType.THREE_WHEELER, new NoReservationPolicy()));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addParkingSpot(new ParkingSpot("F2S1", VehicleType.FOUR_WHEELER, new SeniorCitizenPolicy()));
        floor2.addParkingSpot(new ParkingSpot("F2S2", VehicleType.FOUR_WHEELER, new DisabledPolicy()));
        floor2.addParkingSpot(new ParkingSpot("F2S3", VehicleType.THREE_WHEELER, new NoReservationPolicy()));

        floors.add(floor1);
        floors.add(floor2);
        ParkingLot parkingLot = new ParkingLot(floors, new TimeBasedPaymentStrategy(50), new NearestSpotAllocationStrategy());

        ParkingLotService service = new ParkingLotService(parkingLot, new ParkingTicketDAO());

        ParkingTicket t1 = service.allocateSpot(vehicle1);
        ParkingTicket t2 = service.allocateSpot(vehicle2);
        ParkingTicket t3 = service.allocateSpot(vehicle3);
        ParkingTicket t4 = service.allocateSpot(vehicle4);
        ParkingTicket t5 = service.allocateSpot(vehicle5);

        try { Thread.sleep(1000000); } catch (InterruptedException e) {}

        service.processPayment(t1);
        service.processPayment(t2);
        service.processPayment(t3);
        service.processPayment(t4);
        service.processPayment(t5);
    }
}