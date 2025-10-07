/**
 * Main class to demonstrate inheritance concepts
 * DCIT50 Laboratory 3 - Inheritance
 * 
 * This program demonstrates:
 * - Class inheritance (Car, Motorcycle, Truck extend Vehicle)
 * - Method overriding (displayInfo, calculateDepreciation, start)
 * - Polymorphism (using Vehicle reference for different types)
 * - Encapsulation (protected and private access modifiers)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== DCIT50 Lab 3: Inheritance Demonstration ===\n");
        
        // Create instances of different vehicle types
        Car car1 = new Car("Toyota", "Camry", 2022, 35000.0, 4, "Gasoline");
        Motorcycle moto1 = new Motorcycle("Harley-Davidson", "Road King", 2023, 
                                          25000.0, "Cruiser", 1745);
        Truck truck1 = new Truck("Ford", "F-150", 2021, 45000.0, 3.5, true);
        
        // Demonstrate polymorphism - storing different types in Vehicle array
        Vehicle[] vehicles = {car1, moto1, truck1};
        
        System.out.println("--- Vehicle Information ---\n");
        
        // Display information for all vehicles using polymorphism
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("Vehicle " + (i + 1) + ":");
            vehicles[i].displayInfo();
            System.out.println();
        }
        
        System.out.println("--- Starting Vehicles ---\n");
        
        // Demonstrate method overriding
        for (Vehicle v : vehicles) {
            v.start();
        }
        
        System.out.println("\n--- Depreciation Calculation (5 years) ---\n");
        
        // Calculate depreciation for each vehicle
        for (int i = 0; i < vehicles.length; i++) {
            double depreciation = vehicles[i].calculateDepreciation(5);
            System.out.println("Vehicle " + (i + 1) + " depreciation: $" + depreciation);
        }
        
        System.out.println("\n--- Vehicle-Specific Methods ---\n");
        
        // Demonstrate specific methods for each type
        car1.openTrunk();
        moto1.wheelie();
        truck1.loadCargo(2.5);
        truck1.loadCargo(5.0); // Exceeds capacity
        
        System.out.println("\n--- Stopping Vehicles ---\n");
        
        // Stop all vehicles
        for (Vehicle v : vehicles) {
            v.stop();
        }
        
        System.out.println("\n=== End of Demonstration ===");
    }
}
