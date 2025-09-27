package org.example.repository;

import org.example.model.Driver;
import org.example.model.ParkingTicket;

import java.util.HashMap;
import java.util.Map;

public class ParkingTicketDAO {
    private static final Map<Driver, ParkingTicket> activeTickets = new HashMap<>();

    public Map<Driver, ParkingTicket> getActiveTickets(){
        return activeTickets;
    }

    public void issueTicket(Driver driver, ParkingTicket parkingTicket){
        activeTickets.put(driver, parkingTicket);
    }

    public void removeTicket(Driver driver){
        activeTickets.remove(driver);
    }
}
