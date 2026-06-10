package services;

import exceptions.CustomExceptions.InvalidTicketException;
import exceptions.CustomExceptions.SlotNotAvailableException;
import exceptions.CustomExceptions.VehicleAlreadyParkedException;
import model.Payment;
import model.ParkingTicket;
import model.Vehicle;
import model.VehicleType;


public interface IParkingService {

    ParkingTicket park(Vehicle vehicle)
            throws SlotNotAvailableException, VehicleAlreadyParkedException;

    Payment exit(int ticketId)
            throws InvalidTicketException;

    int getAvailableSlotCount(VehicleType type);
}
