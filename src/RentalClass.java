package src;

import java.math.BigDecimal;

// This enum represents the rental classes required by the project.
// Each class has:
// 1) daily rental price
// 2) maximum number of passengers
// 3) comfort level rank (used when total costs are equal)
public enum RentalClass {

    ECONOMY(new BigDecimal("45"), 4, 1, "Poor"),
    INTERMEDIATE(new BigDecimal("50"), 4, 2, "Medium"),
    STANDARD(new BigDecimal("55"), 5, 3, "Good"),
    VAN(new BigDecimal("70"), 7, 2, "Medium");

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