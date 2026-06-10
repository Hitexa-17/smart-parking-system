package model;

/**
 * WHY WE CHANGED THIS:
 *
 * 1. `private final int hourlyRate` — added `final`.
 *    An enum's data should never change after it is created.
 *    If it's not going to change, declare it final. This communicates
 *    intent to anyone reading the code and prevents accidental mutation.
 *
 * 2. Added `getDisplayName()` — a small but powerful addition.
 *    An interviewer will ask: "how would you print a user-friendly name?"
 *    If you answer "I just use .name()" they know you haven't thought
 *    about separation of concerns. A display name belongs in the enum itself.
 *
 * OOP CONCEPT DEMONSTRATED: Encapsulation
 * The enum owns its own rate and its own display name.
 * Nobody outside needs to maintain a switch-case to get "Car" from CAR.
 */
public enum VehicleType {

    BIKE(10,    "Bike"),
    SCOOTER(10, "Scooter"),
    CAR(20,     "Car"),
    TRUCK(50,   "Truck");

    private final int hourlyRate;      // final: rates never change at runtime
    private final String displayName;  // user-friendly label

    VehicleType(int hourlyRate, String displayName) {
        this.hourlyRate  = hourlyRate;
        this.displayName = displayName;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public String getDisplayName() {
        return displayName;
    }
}
