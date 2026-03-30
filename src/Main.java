package src;

import java.util.List;
import java.util.Scanner;

// Main application class
public class Main {

    public static void main(String[] args) {

        RentalService rentalService = new RentalService();

        System.out.println("=================================================");
        System.out.println("       Secure Car Rental Recommendation App      ");
        System.out.println("=================================================");
        System.out.println("This system recommends the best car based on:");
        System.out.println("1) Number of passengers");
        System.out.println("2) Number of rental days");
        System.out.println("3) Trip mileage");
        System.out.println("The system selects the lowest total cost first,");
        System.out.println("then the better comfort level if there is a tie.");
        System.out.println();

        try (Scanner scanner = new Scanner(System.in)) {

            // Read and validate user input
            int passengers = InputValidator.readIntInRange(
                    scanner,
                    "Enter number of passengers (1-7): ",
                    1,
                    7
            );

            int rentalDays = InputValidator.readIntInRange(
                    scanner,
                    "Enter number of rental days (1-365): ",
                    1,
                    365
            );

            double mileage = InputValidator.readDoubleInRange(
                    scanner,
                    "Enter trip mileage (0.1 - 100000): ",
                    0.1,
                    100000
            );

            // Ask service for best recommendations
            List<Car> bestCars = rentalService.getBestCars(passengers, rentalDays, mileage);

            // If no result exists
            if (bestCars.isEmpty()) {
                System.out.println();
                System.out.println("No available car can support " + passengers + " passengers.");
                return;
            }

            // Print final recommendation(s)
            System.out.println();
            System.out.println("================ RECOMMENDATION =================");

            for (Car car : bestCars) {
                System.out.println("Car Name       : " + car.getName());
                System.out.println("Category       : " + car.getCategory());
                System.out.println("Rental Class   : " + car.getRentalClass());
                System.out.println("Passenger Cap. : " + car.getRentalClass().getMaxPassengers());
                System.out.println("Comfort Level  : " + car.getRentalClass().getComfortLabel());
                System.out.println("MPG            : " + car.getMpg());
                System.out.println("Rental Cost    : $" + car.calculateRentalCost(rentalDays));
                System.out.println("Fuel Cost      : $" + car.calculateFuelCost(mileage));
                System.out.println("Total Cost     : $" + car.calculateTotalCost(rentalDays, mileage));
                System.out.println("-------------------------------------------------");
            }
        }
    }
}