package src;

import java.math.BigDecimal;

// SP: Least Privilege
// SP: Simplicity of Design
// Rental rules are centralized in one fixed enum to protect system integrity and avoid scattered logic.
public enum RentalClass {

    // SR: Protect internal rental rules from modification
    // These fixed values define the official rental classes, rates, capacities, and comfort levels.   
    ECONOMY(new BigDecimal("45"), 4, 1, "Poor"),
    INTERMEDIATE(new BigDecimal("50"), 4, 2, "Medium"),
    STANDARD(new BigDecimal("55"), 5, 3, "Good"),
    VAN(new BigDecimal("70"), 7, 2, "Medium");

    // SP: Least Privilege
    // Fields are private and final so they cannot be changed externally after initialization.   
    private final BigDecimal dailyRate;
    private final int maxPassengers;
    private final int comfortRank;
    private final String comfortLabel;

    RentalClass(BigDecimal dailyRate, int maxPassengers, int comfortRank, String comfortLabel) {
        this.dailyRate = dailyRate;
        this.maxPassengers = maxPassengers;
        this.comfortRank = comfortRank;
        this.comfortLabel = comfortLabel;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    public int getComfortRank() {
        return comfortRank;
    }

    public String getComfortLabel() {
        return comfortLabel;
    }
}