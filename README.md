# Sialana_Lab3 - DCIT50 Laboratory 3: Inheritance

## Overview
This repository contains the implementation for Laboratory 3 of DCIT50, demonstrating Object-Oriented Programming (OOP) inheritance concepts using Java.

## Concepts Demonstrated
- **Class Inheritance**: Creating a base class (Vehicle) and derived classes (Car, Motorcycle, Truck)
- **Method Overriding**: Overriding methods like `displayInfo()`, `calculateDepreciation()`, and `start()`
- **Polymorphism**: Using parent class references to hold objects of derived classes
- **Encapsulation**: Using protected and private access modifiers appropriately

## Class Structure
```
Vehicle (Base Class)
├── Car (Derived Class)
├── Motorcycle (Derived Class)
└── Truck (Derived Class)
```

### Vehicle Class (Base Class)
- **Attributes**: brand, model, year, price
- **Methods**: displayInfo(), calculateDepreciation(), start(), stop()

### Car Class (Extends Vehicle)
- **Additional Attributes**: numberOfDoors, fuelType
- **Overridden Methods**: displayInfo(), calculateDepreciation(), start()
- **Specific Methods**: openTrunk()

### Motorcycle Class (Extends Vehicle)
- **Additional Attributes**: type, engineCC
- **Overridden Methods**: displayInfo(), calculateDepreciation(), start()
- **Specific Methods**: wheelie()

### Truck Class (Extends Vehicle)
- **Additional Attributes**: cargoCapacity, fourWheelDrive
- **Overridden Methods**: displayInfo(), calculateDepreciation(), start()
- **Specific Methods**: loadCargo()

## How to Run
1. Compile all Java files:
   ```bash
   javac *.java
   ```

2. Run the main program:
   ```bash
   java Main
   ```

## Expected Output
The program demonstrates:
1. Creating instances of different vehicle types
2. Displaying vehicle information using polymorphism
3. Method overriding with different behaviors
4. Calculating depreciation with type-specific rates
5. Executing vehicle-specific methods

## Files
- `Vehicle.java` - Base class implementation
- `Car.java` - Car class (derived from Vehicle)
- `Motorcycle.java` - Motorcycle class (derived from Vehicle)
- `Truck.java` - Truck class (derived from Vehicle)
- `Main.java` - Main program demonstrating inheritance concepts

## Author
Laboratory assignment for DCIT50 - Object-Oriented Programming