package services;

import exceptions.CustomExceptions.InvalidTicketException;
import exceptions.CustomExceptions.SlotNotAvailableException;
import exceptions.CustomExceptions.VehicleAlreadyParkedException;
import model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;


public class ParkingManager implements IParkingService {

    private final List<ParkingSlot>   parkingSlots;
    private final List<ParkingTicket> activeTickets;
    private final AtomicInteger       ticketCounter;

    public ParkingManager(int totalSlots) {
        this.parkingSlots  = new ArrayList<>();
        this.activeTickets = new ArrayList<>();
        this.ticketCounter = new AtomicInteger(1);
        initializeSlots(totalSlots);
    }


    private void initializeSlots(int totalSlots) {

        int carSlots     = totalSlots / 2;
        int truckSlots   = totalSlots / 5;
        int bikeSlots    = totalSlots / 5;
        int scooterSlots = totalSlots - carSlots - truckSlots - bikeSlots;

        int slotNum = 1;
        for (int i = 0; i < carSlots;     i++) parkingSlots.add(new ParkingSlot(slotNum++, VehicleType.CAR));
        for (int i = 0; i < truckSlots;   i++) parkingSlots.add(new ParkingSlot(slotNum++, VehicleType.TRUCK));
        for (int i = 0; i < bikeSlots;    i++) parkingSlots.add(new ParkingSlot(slotNum++, VehicleType.BIKE));
        for (int i = 0; i < scooterSlots; i++) parkingSlots.add(new ParkingSlot(slotNum++, VehicleType.SCOOTER));
    }


    @Override
    public ParkingTicket park(Vehicle vehicle)
            throws SlotNotAvailableException, VehicleAlreadyParkedException {


        boolean alreadyParked = activeTickets.stream()
                .anyMatch(t -> t.getVehicle().equals(vehicle));

        if (alreadyParked) {
            throw new VehicleAlreadyParkedException(vehicle.getVehicleNumber());
        }


        ParkingSlot slot = findAvailableSlot(vehicle.getVehicleType());
        if (slot == null) {
            throw new SlotNotAvailableException(vehicle.getVehicleType());
        }


        slot.setOccupied(true);
        slot.setParkedVehicle(vehicle);


        ParkingTicket ticket = new ParkingTicket(
                ticketCounter.getAndIncrement(),
                vehicle,
                slot.getSlotNumber(),
                LocalDateTime.now()
        );

        activeTickets.add(ticket);
        return ticket;
    }

    @Override
    public Payment exit(int ticketId) throws InvalidTicketException {


        ParkingTicket ticket = activeTickets.stream()
                .filter(t -> t.getTicketId() == ticketId)
                .findFirst()
                .orElseThrow(() -> new InvalidTicketException(ticketId));


        ticket.setExitTime(LocalDateTime.now());


        long   hours     = ticket.getParkingDurationHours();
        int    ratePerHr = ticket.getVehicle().getVehicleType().getHourlyRate();
        double fee       = hours * ratePerHr;


        Payment payment = new Payment(ticket, fee);
        payment.markCompleted();


        Optional<ParkingSlot> occupiedSlot = parkingSlots.stream()
                .filter(s -> s.getSlotNumber() == ticket.getAssignedSlot())
                .findFirst();

        occupiedSlot.ifPresent(s -> {
            s.setOccupied(false);
            s.setParkedVehicle(null);
        });


        activeTickets.remove(ticket);

        return payment;
    }

    @Override
    public int getAvailableSlotCount(VehicleType type) {
        return (int) parkingSlots.stream()
                .filter(s -> s.getSlotType() == type && !s.isOccupied())
                .count();
    }


    private ParkingSlot findAvailableSlot(VehicleType type) {
        return parkingSlots.stream()
                .filter(s -> s.getSlotType() == type && !s.isOccupied())
                .findFirst()
                .orElse(null);
    }
}
