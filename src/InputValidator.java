package src;

import java.util.Scanner;

// This class is responsible for safely reading and validating user input.
public class InputValidator {

    private InputValidator() {
        // Prevent creating objects from this utility class
    }

    // Reads an integer within a specific range
    public static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                if (input == null || input.isBlank()) {
                    throw new IllegalArgumentException("Input cannot be empty.");
                }

                // Accept digits only for integer values
                if (!input.matches("\\d+")) {
                    throw new IllegalArgumentException("Please enter whole numbers only.");
                }

                int value = Integer.parseInt(input);

                if (value < min || value > max) {
                    throw new IllegalArgumentException("Value must be between " + min + " and " + max + ".");
                }

                return value;

            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }

    // Reads a decimal number within a specific range
    public static double readDoubleInRange(Scanner scanner, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                if (input == null || input.isBlank()) {
                    throw new IllegalArgumentException("Input cannot be empty.");
                }

                double value = Double.parseDouble(input);

                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    throw new IllegalArgumentException("Input must be a valid real number.");
                }

                if (value < min || value > max) {
                    throw new IllegalArgumentException("Value must be between " + min + " and " + max + ".");
                }

                return value;

            } catch (NumberFormatException ex) {
                System.out.println("Invalid input: please enter a valid decimal number.");
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }
}