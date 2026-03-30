package src;

import java.math.BigDecimal;
import java.math.RoundingMode;

// This class represents one car in the rental system.
public class Car {

    // Fixed gas price per gallon from the project description
    private static final BigDecimal GAS_PRICE = new BigDecimal("2.25");

    private final String name;          // Example: Toyota Camry LE 2025
    private final String category;      // Example: Sedan, SUV, Truck
    private final RentalClass rentalClass;
    private final int mpg;              // Miles per gallon

    public Car(String name, String category, RentalClass rentalClass, int mpg) {
        // Basic validation to keep object data safe and correct
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Car name cannot be empty.");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Car category cannot be empty.");
        }

        if (rentalClass == null) {
            throw new IllegalArgumentException("Rental class cannot be null.");
        }

        if (mpg <= 0) {
            throw new IllegalArgumentException("MPG must be greater than 0.");
        }

        this.name = name;
        this.category = category;
        this.rentalClass = rentalClass;
        this.mpg = mpg;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public RentalClass getRentalClass() {
        return rentalClass;
    }

    public int getMpg() {
        return mpg;
    }

    // Calculates rental cost only
    // Formula: rentalDays × daily rate
    public BigDecimal calculateRentalCost(int rentalDays) {
        return rentalClass.getDailyRate()
                .multiply(BigDecimal.valueOf(rentalDays))
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Calculates fuel cost
    // Formula: (mileage / MPG) × 2.25
    public BigDecimal calculateFuelCost(double mileage) {
        BigDecimal gallonsNeeded = BigDecimal.valueOf(mileage)
                .divide(BigDecimal.valueOf(mpg), 10, RoundingMode.HALF_UP);

        return gallonsNeeded.multiply(GAS_PRICE)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Calculates total cost
    // Formula: rental cost + fuel cost
    public BigDecimal calculateTotalCost(int rentalDays, double mileage) {
        return calculateRentalCost(rentalDays)
                .add(calculateFuelCost(mileage))
                .setScale(2, RoundingMode.HALF_UP);
    }
}