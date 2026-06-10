package exceptions;

import model.VehicleType;


public class CustomExceptions {


    private CustomExceptions() {}


    public static class SlotNotAvailableException extends RuntimeException {

        private final VehicleType vehicleType;   // store WHAT type failed → useful for logging

        public SlotNotAvailableException(VehicleType vehicleType) {
            super("No available slot for vehicle type: " + vehicleType
                  + ". Parking lot is full for this category.");
            this.vehicleType = vehicleType;
        }

        public VehicleType getVehicleType() {
            return vehicleType;
        }
    }


    public static class InvalidTicketException extends RuntimeException {

        private final int ticketId;

        public InvalidTicketException(int ticketId) {
            super("No active ticket found with ID: " + ticketId
                  + ". It may have already been used or never existed.");
            this.ticketId = ticketId;
        }

        public int getTicketId() {
            return ticketId;
        }
    }


    public static class VehicleAlreadyParkedException extends RuntimeException {

        private final String vehicleNumber;

        public VehicleAlreadyParkedException(String vehicleNumber) {
            super("Vehicle is already parked in this lot: " + vehicleNumber);
            this.vehicleNumber = vehicleNumber;
        }

        public String getVehicleNumber() {
            return vehicleNumber;
        }
    }
}
