package src;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;

// SP: Simplicity of Design
// This class has one responsibility: manage the fleet and apply recommendation logic securely.
public class RentalService {

    // SP: Least Privilege
    // The fleet is private and final to reduce external modification risk.
    private final List<Car> fleet;

    public RentalService() {
        fleet = new ArrayList<>();
        loadCars();
    }

    // SP: Simplicity of Design
    // All car loading is centralized in one method.
    private void loadCars() {
        // SR: Reject invalid car objects
        // If any car data is invalid, Car constructor will reject it safely.
        // ECONOMY
        fleet.add(new Car("BMW 230i Coupe 2025", "Coupe", RentalClass.ECONOMY, 30));

        // INTERMEDIATE
        fleet.add(new Car("Honda Civic LX 2025", "Sedan", RentalClass.INTERMEDIATE, 34));
        fleet.add(new Car("Toyota Camry LE 2025", "Hybrid Sedan", RentalClass.INTERMEDIATE, 51));
        fleet.add(new Car("Hyundai Elantra Hybrid Blue 2025", "Hybrid Sedan", RentalClass.INTERMEDIATE, 54));

        // STANDARD
        fleet.add(new Car("Nissan Kicks Play S 2025", "Subcompact SUV", RentalClass.STANDARD, 33));
        fleet.add(new Car("Subaru Crosstrek Premium 2025", "Crossover", RentalClass.STANDARD, 29));
        fleet.add(new Car("Toyota RAV4 LE 2025", "Compact SUV", RentalClass.STANDARD, 30));
        fleet.add(new Car("Ford Maverick XL Hybrid 2025", "Pickup Truck", RentalClass.STANDARD, 38));

        // VAN
        fleet.add(new Car("Honda Odyssey EX-L 2025", "Van / Minivan", RentalClass.VAN, 22));
    }
    
    // SR: Protect internal rental rules from modification
    // SP: Least Privilege
    // Expose a read-only fleet view so outside code cannot modify the internal list.
    public List<Car> getFleet() {
        return Collections.unmodifiableList(fleet);
    }

    // SR: Recommend only eligible vehicles
    // SP: Complete Mediation
    // The recommendation logic re-checks the validated request before using it.
    
    // Returns the best matching cars based on:
    // 1) passenger capacity
    // 2) lowest total cost
    // 3) highest comfort if costs are equal
    public List<Car> getBestCars(TripRequest request) {
        if (request == null) {
            // SP: Fail-Safe Default
            // Deny processing if the request object is missing or invalid.            
            throw new IllegalArgumentException("Trip request cannot be null.");
        }

        List<Car> eligibleCars = new ArrayList<>();

        // SR: Recommend only eligible vehicles
        // SP: Complete Mediation
        // Every car is checked again before it is considered eligible.
        for (Car car : fleet) {
            // SP: Defense in Depth
            // Extra defensive check in case a null car is ever introduced into the fleet.
            if (car == null) {
                continue;
            }

            // SR: Recommend only eligible vehicles
            // Only cars that can support the required passenger count are allowed.
            if (car.getRentalClass().getMaxPassengers() >= request.passengers()) {
                eligibleCars.add(car);
            }
        }

        // SP: Fail-Safe Default
        // If no car meets the safety/eligibility conditions, return no recommendation.
        if (eligibleCars.isEmpty()) {
            return new ArrayList<>();
        }

        // SR: Preserve accuracy of financial calculations
        // Cars are ordered by total cost first, then comfort, then name.
        // This directly enforces the project rule safely and consistently.       
        eligibleCars.sort(
                Comparator.comparing((Car c) -> c.calculateTotalCost(request.rentalDays(), request.mileage()))
                        .thenComparing((Car c) -> c.getRentalClass().getComfortRank(), Comparator.reverseOrder())
                        .thenComparing(Car::getName)
        );

        // SR7: Preserve accuracy of financial calculations
        // Get the minimum total cost after sorting.
        BigDecimal lowestCost = eligibleCars.get(0).calculateTotalCost(request.rentalDays(), request.mileage());

        // SR: Recommend only eligible vehicles
        // Among cheapest cars, choose the highest comfort rank.
        int bestComfort = eligibleCars.stream()
                .filter(c -> c.calculateTotalCost(request.rentalDays(), request.mileage()).compareTo(lowestCost) == 0)
                .mapToInt(c -> c.getRentalClass().getComfortRank())
                .max()
                .orElse(0);

        // Return only the cars that match both:
        // 1) lowest total cost
        // 2) best comfort among cheapest options
        List<Car> bestCars = new ArrayList<>();

        for (Car car : eligibleCars) {
            boolean sameLowestCost = car.calculateTotalCost(request.rentalDays(), request.mileage()).compareTo(lowestCost) == 0;
            boolean sameBestComfort = car.getRentalClass().getComfortRank() == bestComfort;

            if (sameLowestCost && sameBestComfort) {
                bestCars.add(car);
            }
        }

        return bestCars;
    }
}