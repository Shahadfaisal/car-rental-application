package src;

import java.math.BigDecimal;
import java.math.RoundingMode;

    // SP: Simplicity of Design
    // This class has one clear responsibility: represent a car and calculate its costs.
    // SP: Least Privilege
    // The fields are private and final, so internal car data cannot be modified directly from outside.
public class Car {
    // SR: Preserve accuracy of financial calculations
    // Using BigDecimal for money avoids precision issues that can happen with float/double.
    // SR: Protect internal rental rules from modification
    // Gas price is fixed inside the system and not controlled by user input.
    private static final BigDecimal GAS_PRICE = new BigDecimal("2.25");
    
    // SP: Least Privilege
    // These fields are private final to reduce unauthorized modification after object creation.
    private final String name;          
    private final String category;     
    private final RentalClass rentalClass;
    private final int mpg;              // Miles per gallon

    public Car(String name, String category, RentalClass rentalClass, int mpg) {
        
        // SR: Reject invalid car objects
        // SP: Fail-Safe Default
        // If the car name is invalid, object creation is denied by default.
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Car name cannot be empty.");
        }

        // SR: Reject invalid car objects
        // SP: Fail-Safe Default
        // Prevent creating a car with missing/invalid category.
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Car category cannot be empty.");
        }

        // SR: Reject invalid car objects
        // SP: Fail-Safe Default
        // Prevent creating a car without a valid rental class.
        if (rentalClass == null) {
            throw new IllegalArgumentException("Rental class cannot be null.");
        }

        // SR: Reject invalid car objects
        // SP: Fail-Safe Default
        // MPG must be positive to avoid invalid state and unsafe calculations.
        if (mpg <= 0) {
            throw new IllegalArgumentException("MPG must be greater than 0.");
        }

        // SP: Least Privilege
        // Save validated values only after checks are passed.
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

    // SR: Preserve accuracy of financial calculations
    // Uses BigDecimal and explicit rounding for correct rental cost computation.
    public BigDecimal calculateRentalCost(int rentalDays) {
        return rentalClass.getDailyRate()
                .multiply(BigDecimal.valueOf(rentalDays))
                .setScale(2, RoundingMode.HALF_UP);
    }

    // SR: Preserve accuracy of financial calculations
    // Uses validated MPG and fixed gas price to compute fuel cost safely and accurately.
    
    // Formula: (mileage / MPG) × 2.25
    public BigDecimal calculateFuelCost(double mileage) {
        BigDecimal gallonsNeeded = BigDecimal.valueOf(mileage)
                .divide(BigDecimal.valueOf(mpg), 10, RoundingMode.HALF_UP);

        return gallonsNeeded.multiply(GAS_PRICE)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // SR: Preserve accuracy of financial calculations
    // Final trip cost is computed from rental + fuel cost using precise arithmetic.
    public BigDecimal calculateTotalCost(int rentalDays, double mileage) {
        return calculateRentalCost(rentalDays)
                .add(calculateFuelCost(mileage))
                .setScale(2, RoundingMode.HALF_UP);
    }
}