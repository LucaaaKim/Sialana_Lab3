/**
 * Derived class representing a Truck
 * Extends Vehicle class demonstrating inheritance
 */
public class Truck extends Vehicle {
    // Additional attributes specific to Truck
    private double cargoCapacity; // in tons
    private boolean fourWheelDrive;
    
    /**
     * Constructor for Truck class
     */
    public Truck(String brand, String model, int year, double price,
                 double cargoCapacity, boolean fourWheelDrive) {
        // Call parent constructor
        super(brand, model, year, price);
        this.cargoCapacity = cargoCapacity;
        this.fourWheelDrive = fourWheelDrive;
    }
    
    /**
     * Override displayInfo to include truck-specific information
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Cargo Capacity: " + cargoCapacity + " tons");
        System.out.println("4WD: " + (fourWheelDrive ? "Yes" : "No"));
        System.out.println("Vehicle Type: Truck");
    }
    
    /**
     * Override calculateDepreciation for trucks
     */
    @Override
    public double calculateDepreciation(int years) {
        // Trucks depreciate slower - 8% per year
        return price * 0.08 * years;
    }
    
    /**
     * Override start method
     */
    @Override
    public void start() {
        System.out.println("Truck heavy-duty engine starting...");
    }
    
    /**
     * Truck-specific method
     */
    public void loadCargo(double weight) {
        if (weight <= cargoCapacity) {
            System.out.println("Loading " + weight + " tons of cargo...");
        } else {
            System.out.println("Warning: Cargo weight exceeds capacity!");
        }
    }
}
