package src;

// SP: Defense in Depth
// This record adds a second validation layer after InputValidator.
// SP: Simplicity of Design
// It cleanly groups the trip input into one validated object.
public record TripRequest(int passengers, int rentalDays, double mileage) {

    // SR: Reject invalid trip requests
    // Fixed validation boundaries for trusted trip data.
    private static final int MAX_PASSENGERS = 7;
    private static final int MAX_DAYS = 365;
    private static final double MAX_MILEAGE = 100000.0;

    public TripRequest {
        // SR: Reject invalid trip requests
        // SP: Fail-Safe Default
        // Deny creation of a request with invalid passenger count.
        if (passengers < 1 || passengers > MAX_PASSENGERS) {
            throw new IllegalArgumentException("Passengers must be between 1 and 7.");
        }

        // SR: Reject invalid trip requests
        // SP: Fail-Safe Default
        // Deny creation of a request with invalid rental days.
        if (rentalDays < 1 || rentalDays > MAX_DAYS) {
            throw new IllegalArgumentException("Rental days must be between 1 and 365.");
        }

        // SR: Reject invalid trip requests
        // SP: Complete Mediation
        // Re-check mileage for unsafe floating-point values.
        if (Double.isNaN(mileage) || Double.isInfinite(mileage)) {
            throw new IllegalArgumentException("Mileage must be a valid real number.");
        }

        // SR: Reject invalid trip requests
        // SP: Fail-Safe Default
        // Deny creation of a request with invalid mileage range.
        if (mileage <= 0 || mileage > MAX_MILEAGE) {
            throw new IllegalArgumentException("Mileage must be between 0.1 and 100000.");
        }
    }
}