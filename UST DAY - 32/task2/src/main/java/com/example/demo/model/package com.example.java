package com.example.fuelefficiency;

import com.example.fuelefficiency.exception.InvalidDistanceException;
import com.example.fuelefficiency.exception.InvalidFuelException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.InputMismatchException;
import java.util.Scanner;

@SpringBootApplication
public class FuelEfficiencyCalculatorApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(FuelEfficiencyCalculatorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // TODO: Implement the main program logic here.
        // 1. Initialize a Scanner object to read user input.
        // 2. Create a loop that continues until both distance and fuel inputs are successfully validated (i.e., no InvalidDistanceException or InvalidFuelException is thrown).
        // 3. Inside the loop:
        //    a. Prompt the user with "Enter distance traveled (in km):"
        //    b. Call the `getDistanceTraveled(scanner)` method to obtain the validated distance.
        //    c. Prompt the user with "Enter fuel consumed (in liters):"
        //    d. Call the `getFuelConsumed(scanner)` method to obtain the validated fuel.
        //    e. Include a try-catch block to handle `InvalidDistanceException` and `InvalidFuelException`. If either is caught, print the exception's message and ensure the loop continues to re-prompt for both values.
        // 4. Once both inputs are successfully validated (the loop finishes without exceptions),
        //    a. Call the `calculateFuelEfficiency(distance, fuel)` method.
        //    b. Print the result to the console in the format: "Fuel Efficiency: <value> km/liter" (format value to two decimal places).
        // 5. Close the Scanner object to prevent resource leaks.
        
        // Example variables you might use:
        // Scanner scanner = new Scanner(System.in);
        // double distance = 0;
        // double fuel = 0;
        // boolean inputsValidated = false;
        
        // ... your implementation goes here ...
    }

    public static double getDistanceTraveled(Scanner scanner) throws InvalidDistanceException {
        // TODO: Implement this method.
        // Reads the distance traveled from the provided Scanner.
        // It should handle non-double input by printing "Invalid input for distance. Please enter a decimal value:" 
        // and re-prompting until a valid double is entered.
        // If the double value is less than or equal to 0, it must throw an InvalidDistanceException with a clear message.
        // Otherwise, it returns the validated positive double distance.
        //
        // Example message for InvalidDistanceException: "Distance traveled cannot be less than or equal to 0."
        return 0.0; // Placeholder
    }

    public static double getFuelConsumed(Scanner scanner) throws InvalidFuelException {
        // TODO: Implement this method.
        // Reads the fuel consumed from the provided Scanner.
        // It should handle non-double input by printing "Invalid input for fuel. Please enter a decimal value:" 
        // and re-prompting until a valid double is entered.
        // If the double value is less than or equal to 0, it must throw an InvalidFuelException with a clear message.
        // Otherwise, it returns the validated positive double fuel amount.
        //
        // Example message for InvalidFuelException: "Fuel consumed cannot be less than or equal to 0."
        return 0.0; // Placeholder
    }

    public static double calculateFuelEfficiency(double distance, double fuel) {
        // TODO: Implement this method.
        // This method calculates and returns the fuel efficiency (distance / fuel).
        // You can assume that the 'distance' and 'fuel' values passed into this method
        // have already been thoroughly validated (i.e., they are positive doubles).
        return 0.0; // Placeholder
    }
}
