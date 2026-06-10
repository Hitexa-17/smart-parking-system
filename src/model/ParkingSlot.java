package model;


public class ParkingSlot {

    private final int slotNumber;       // final: slot 4 is always slot 4
    private final VehicleType slotType; // final: a bike slot never becomes a truck slot
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotNumber, VehicleType slotType) {
        this.slotNumber    = slotNumber;
        this.slotType      = slotType;
        this.isOccupied    = false;  // always starts empty — no need for the caller to pass this
        this.parkedVehicle = null;
    }



    public int getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getSlotType() {
        return slotType;
    }


    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }


    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }

    public void setParkedVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }

    @Override
    public String toString() {
        return "ParkingSlot{" +
               "slotNumber=" + slotNumber +
               ", type=" + slotType.getDisplayName() +
               ", occupied=" + isOccupied +
               '}';
    }
}
