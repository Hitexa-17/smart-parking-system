package model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingTicket {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final int ticketId;
    private final Vehicle vehicle;
    private final int assignedSlot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;   // set later when vehicle exits — NOT final

    public ParkingTicket(int ticketId, Vehicle vehicle, int assignedSlot, LocalDateTime entryTime) {
        this.ticketId     = ticketId;
        this.vehicle      = vehicle;
        this.assignedSlot = assignedSlot;
        this.entryTime    = entryTime;
        this.exitTime     = null;  // vehicle hasn't left yet
    }



    public int getTicketId()              {
        return ticketId;
    }

    public Vehicle getVehicle()           {
        return vehicle;
    }

    public int getAssignedSlot()          {
        return assignedSlot;
    }

    public LocalDateTime getEntryTime()   {
        return entryTime;
    }

    public LocalDateTime getExitTime()    {
        return exitTime;
    }



    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }


    public long getParkingDurationHours() {
        if (exitTime == null) {
            throw new IllegalStateException(
                "Cannot calculate duration: vehicle has not exited yet (Ticket #" + ticketId + ")"
            );
        }
        long hours = Duration.between(entryTime, exitTime).toHours();
        return Math.max(1, hours);  // minimum 1 hour charged
    }

    @Override
    public String toString() {
        return "Ticket #" + ticketId +
               " | Vehicle: " + vehicle.getVehicleNumber() +
               " | Slot: " + assignedSlot +
               " | Entry: " + entryTime.format(FORMATTER);
    }
}
