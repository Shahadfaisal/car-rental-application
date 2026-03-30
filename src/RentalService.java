package src;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// This class contains:
// 1) the fleet of cars
// 2) the business logic for selecting the best car
public class RentalService {

    private final List<Car> fleet;

    public RentalService() {
        fleet = new ArrayList<>();
        loadCars();
    }

    // Loads the 9 selected cars into the system
    private void loadCars() {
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

    public List<Car> getFleet() {
        return fleet;
    }

    // Returns the best matching cars based on:
    // 1) passenger capacity
    // 2) lowest total cost
    // 3) highest comfort if costs are equal
    public List<Car> getBestCars(int passengers, int rentalDays, double mileage) {
        List<Car> eligibleCars = new ArrayList<>();

        // First, keep only cars that can carry the requested number of passengers
        for (Car car : fleet) {
            if (car.getRentalClass().getMaxPassengers() >= passengers) {
                eligibleCars.add(car);
            }
        }

        // If no cars are eligible, return empty list
        if (eligibleCars.isEmpty()) {
            return new ArrayList<>();
        }

        // Sort by:
        // 1) total cost ascending
        // 2) comfort descending
        // 3) name ascending for stable ordering
        eligibleCars.sort(
                Comparator.comparing((Car c) -> c.calculateTotalCost(rentalDays, mileage))
                        .thenComparing((Car c) -> c.getRentalClass().getComfortRank(), Comparator.reverseOrder())
                        .thenComparing(Car::getName)
        );

        // Get the cheapest total cost
        BigDecimal lowestCost = eligibleCars.get(0).calculateTotalCost(rentalDays, mileage);

        // Among cheapest cars, get the best comfort rank
        int bestComfort = eligibleCars.stream()
                .filter(c -> c.calculateTotalCost(rentalDays, mileage).compareTo(lowestCost) == 0)
                .mapToInt(c -> c.getRentalClass().getComfortRank())
                .max()
                .orElse(0);

        // Return only cars with:
        // same lowest total cost + same best comfort
        List<Car> bestCars = new ArrayList<>();

        for (Car car : eligibleCars) {
            boolean sameLowestCost = car.calculateTotalCost(rentalDays, mileage).compareTo(lowestCost) == 0;
            boolean sameBestComfort = car.getRentalClass().getComfortRank() == bestComfort;

            if (sameLowestCost && sameBestComfort) {
                bestCars.add(car);
            }
        }

        return bestCars;
    }
}