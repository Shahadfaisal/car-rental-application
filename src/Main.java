package src;

import java.util.List;
import java.util.Scanner;

// SP: Simplicity of Design
// Main controls the application flow only: read input, create request, call service, print results.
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

            // SR: Validate all user input before processing
            // SP: Complete Mediation
            // All user input must pass through InputValidator before being accepted.           
            int passengers = InputValidator.readIntInRange(
                    scanner,
                    "Enter number of passengers (1-7): ",
                    1,
                    7
            );

            // SR: Validate all user input before processing
            // SP: Complete Mediation
            int rentalDays = InputValidator.readIntInRange(
                    scanner,
                    "Enter number of rental days (1-365): ",
                    1,
                    365
            );

            // SR: Validate all user input before processing
            // SP: Complete Mediation
            double mileage = InputValidator.readDoubleInRange(
                    scanner,
                    "Enter trip mileage (0.1 - 100000): ",
                    0.1,
                    100000
            );

            // SR: Reject invalid trip requests
            // SP: Defense in Depth
            // Second validation layer: even after InputValidator, TripRequest validates the same data again.
            TripRequest request = new TripRequest(passengers, rentalDays, mileage);


            // SR: Recommend only eligible vehicles
            // SP: Complete Mediation
            // The validated request is passed into the service layer for secure recommendation logic.           
            List<Car> bestCars = rentalService.getBestCars(request);

            // SR: Recommend only eligible vehicles
            // SP: Complete Mediation
            // The validated request is passed into the service layer for secure recommendation logic.            
            if (bestCars.isEmpty()) {
                System.out.println();
                System.out.println("No available car can support " + request.passengers() + " passengers.");
                return;
            }

            // Output the final safe recommendation(s)
            System.out.println();
            System.out.println("================ RECOMMENDATION =================");

            for (Car car : bestCars) {
                System.out.println("Car Name       : " + car.getName());
                System.out.println("Category       : " + car.getCategory());
                System.out.println("Rental Class   : " + car.getRentalClass());
                System.out.println("Passenger Cap. : " + car.getRentalClass().getMaxPassengers());
                System.out.println("Comfort Level  : " + car.getRentalClass().getComfortLabel());
                System.out.println("MPG            : " + car.getMpg());

                // SR: Preserve accuracy of financial calculations
                // Use the validated request object as the trusted source for pricing output.              
                System.out.println("Rental Cost    : $" + car.calculateRentalCost(request.rentalDays()));
                System.out.println("Fuel Cost      : $" + car.calculateFuelCost(request.mileage()));
                System.out.println("Total Cost     : $" + car.calculateTotalCost(request.rentalDays(), request.mileage()));
                System.out.println("-------------------------------------------------");
            }
        } catch (IllegalArgumentException ex) {
            // SP: Fail Secure
            // Reject invalid input safely with a controlled message.
            System.out.println("Input rejected: " + ex.getMessage());
        } catch (Exception ex) {
            // SR: Fail safely without exposing internal details
            // SP: Fail Secure
            // Prevent leakage of internal exception details to the user.
            System.out.println("The application could not complete the request safely.");
            System.out.println("Please try again with valid input.");
        }
    }
}