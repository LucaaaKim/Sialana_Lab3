/**
 * Base class representing a generic vehicle
 * Demonstrates OOP inheritance concepts for DCIT50 Lab 3
 */
public class Vehicle {
    // Protected attributes accessible by derived classes
    protected String brand;
    protected String model;
    protected int year;
    protected double price;
    
    /**
     * Constructor to initialize vehicle attributes
     */
    public Vehicle(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }
    
    /**
     * Display vehicle information
     */
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Price: $" + price);
    }
    
    /**
     * Calculate depreciation (can be overridden)
     */
    public double calculateDepreciation(int years) {
        return price * 0.1 * years;
    }
    
    /**
     * Start the vehicle
     */
    public void start() {
        System.out.println("Vehicle is starting...");
    }
    
    /**
     * Stop the vehicle
     */
    public void stop() {
        System.out.println("Vehicle is stopping...");
    }
}
