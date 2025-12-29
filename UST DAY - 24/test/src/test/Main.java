package test;
// Base class: Vehicle
class Vehicle {
    String model;
    double rentalPrice;

    // Constructor to initialize the fields
    public Vehicle(String model, double rentalPrice) {
        this.model = model;
        this.rentalPrice = rentalPrice;
    }

    // Method to calculate rental cost (to be overridden in subclasses)
    public double calculateRentalCost(int days) {
        // Base calculation logic
        // Write your code here to calculate rental cost
        return rentalPrice * days;
    }
}

// Subclass: Car
class Car extends Vehicle {
    int passengerCapacity;

    // Constructor to initialize fields of Car
    public Car(String model, double rentalPrice, int passengerCapacity) {
        super(model, rentalPrice);
        this.passengerCapacity = passengerCapacity;
    }

    // Override calculateRentalCost to add specific surcharge for cars
    @Override
    public double calculateRentalCost(int days) {
        // Write your code here to calculate rental cost for Car
        // Add surcharge logic for car if applicable
        double cost = super.calculateRentalCost(days);
        return cost;
    }
}

// Subclass: Truck
class Truck extends Vehicle {
    double loadCapacity;

    // Constructor to initialize fields of Truck
    public Truck(String model, double rentalPrice, double loadCapacity) {
        super(model, rentalPrice);
        this.loadCapacity = loadCapacity;
    }

    // Override calculateRentalCost to add specific surcharge for trucks
    @Override
    public double calculateRentalCost(int days) {
        // Write your code here to calculate rental cost for Truck
        // Add surcharge logic for truck if applicable
        double cost = super.calculateRentalCost(days);
        return cost;
    }
}

// RentalService class with polymorphic method
class RentalService {
    // Method to print vehicle details
    public static void printVehicleDetails(Vehicle vehicle) {
        // Calculate rental cost for 3 days
        double rentalCost = vehicle.calculateRentalCost(3);
        
        // Print vehicle details
        System.out.println("Model: " + vehicle.model);
        System.out.println("Rental Price per day: " + vehicle.rentalPrice);
        System.out.println("Total Rental Cost for 3 days: " + rentalCost);
    }
}

// Main class to test the solution
public class Main {
    public static void main(String[] args) {
        // Create objects of Car and Truck
        Vehicle car = new Car("CarModel", 50, 6);  // Example Car object
        Vehicle truck = new Truck("TruckModel", 100, 1200);  // Example Truck object
        
        // Call method to print details for each vehicle
        RentalService.printVehicleDetails(car);
        RentalService.printVehicleDetails(truck);
    }
}
