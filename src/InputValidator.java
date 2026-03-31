package src;

import java.util.Scanner;

// SP: Simplicity of Design
// This class has one focused job: safely read and validate user input.
// SP: Complete Mediation
// Every user input must pass through validation before being accepted.
public class InputValidator {

    private InputValidator() {
        // SP: Least Privilege
        // Prevent creating objects from this utility class because it only provides static validation methods.  
    }

    // SR: Validate all user input before processing
    // SP: Complete Mediation
    // Every integer input is checked before it is allowed into the system.   
    public static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                // SR: Validate all user input before processing
                // SP: Fail-Safe Default
                // Reject empty input by default.
                if (input == null || input.isBlank()) {
                    throw new IllegalArgumentException("Input cannot be empty.");
                }

                // SR: Validate all user input before processing
                // SP: Complete Mediation
                // Accept only whole numbers for integer fields.
                if (!input.matches("\\d+")) {
                    throw new IllegalArgumentException("Please enter whole numbers only.");
                }

                int value = Integer.parseInt(input);
                
                // SR: Validate all user input before processing
                // SR: Reject invalid trip requests
                // SP: Fail-Safe Default
                // Reject values outside the allowed range.
                if (value < min || value > max) {
                    throw new IllegalArgumentException("Value must be between " + min + " and " + max + ".");
                }

                return value;

            } catch (IllegalArgumentException ex) {

                // SP: Fail Secure
                // Error is handled safely with a controlled message instead of crashing the program.               
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }

    // SR: Validate all user input before processing
    // SP: Complete Mediation
    // Every decimal input is checked before being accepted.
    public static double readDoubleInRange(Scanner scanner, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                // SR: Validate all user input before processing
                // SP: Fail-Safe Default
                // Reject empty input by default.
                if (input == null || input.isBlank()) {
                    throw new IllegalArgumentException("Input cannot be empty.");
                }

                double value = Double.parseDouble(input);

                // SR: Validate all user input before processing
                // SR: Reject invalid trip requests
                // SP: Complete Mediation
                // Reject special invalid floating-point values.
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    throw new IllegalArgumentException("Input must be a valid real number.");
                }
                
                // SR: Validate all user input before processing
                // SR: Reject invalid trip requests
                // SP: Fail-Safe Default
                // Reject values outside the approved range.
                if (value < min || value > max) {
                    throw new IllegalArgumentException("Value must be between " + min + " and " + max + ".");
                }

                return value;

            } catch (NumberFormatException ex) {
                // SR: Validate all user input before processing
                // SR: Reject invalid trip requests
                // SP: Fail-Safe Default
                // Reject values outside the approved range.
                System.out.println("Invalid input: please enter a valid decimal number.");
            } catch (IllegalArgumentException ex) {
                // SP: Fail Secure
                // Handle validation failures without exposing internal details.               
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }
}