/**
 * Derived class representing a Car
 * Extends Vehicle class demonstrating inheritance
 */
public class Car extends Vehicle {
    // Additional attributes specific to Car
    private int numberOfDoors;
    private String fuelType;
    
    /**
     * Constructor for Car class
     */
    public Car(String brand, String model, int year, double price, 
               int numberOfDoors, String fuelType) {
        // Call parent constructor
        super(brand, model, year, price);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }
    
    /**
     * Override displayInfo to include car-specific information
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Vehicle Type: Car");
    }
    
    /**
     * Override calculateDepreciation for cars
     */
    @Override
    public double calculateDepreciation(int years) {
        // Cars depreciate faster - 15% per year
        return price * 0.15 * years;
    }
    
    /**
     * Override start method
     */
    @Override
    public void start() {
        System.out.println("Car engine starting with " + fuelType + "...");
    }
    
    /**
     * Car-specific method
     */
    public void openTrunk() {
        System.out.println("Opening car trunk...");
    }
}
