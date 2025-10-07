/**
 * Derived class representing a Motorcycle
 * Extends Vehicle class demonstrating inheritance
 */
public class Motorcycle extends Vehicle {
    // Additional attributes specific to Motorcycle
    private String type; // Sport, Cruiser, Touring, etc.
    private int engineCC;
    
    /**
     * Constructor for Motorcycle class
     */
    public Motorcycle(String brand, String model, int year, double price,
                      String type, int engineCC) {
        // Call parent constructor
        super(brand, model, year, price);
        this.type = type;
        this.engineCC = engineCC;
    }
    
    /**
     * Override displayInfo to include motorcycle-specific information
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + type);
        System.out.println("Engine: " + engineCC + " CC");
        System.out.println("Vehicle Type: Motorcycle");
    }
    
    /**
     * Override calculateDepreciation for motorcycles
     */
    @Override
    public double calculateDepreciation(int years) {
        // Motorcycles depreciate slower - 12% per year
        return price * 0.12 * years;
    }
    
    /**
     * Override start method
     */
    @Override
    public void start() {
        System.out.println("Motorcycle " + engineCC + "CC engine roaring to life...");
    }
    
    /**
     * Motorcycle-specific method
     */
    public void wheelie() {
        System.out.println("Performing a wheelie!");
    }
}
