package model;

import java.util.Objects;


public class Vehicle {

    private final String vehicleNumber;
    private final VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle number cannot be null or empty.");
        }
        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null.");
        }
        this.vehicleNumber = vehicleNumber.toUpperCase().trim(); // normalize: "mh12ab1234" → "MH12AB1234"
        this.vehicleType   = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle other = (Vehicle) o;
        return Objects.equals(vehicleNumber, other.vehicleNumber);
    }


    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }


    @Override
    public String toString() {
        return "Vehicle{number='" + vehicleNumber + "', type=" + vehicleType.getDisplayName() + '}';
    }
}
