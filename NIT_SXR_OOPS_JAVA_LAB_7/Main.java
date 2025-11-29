// Parent class: Vehicle
class Vehicle {
    String brandName;

    // Constructor to initialize brandName
    Vehicle(String brandName) {
        this.brandName = brandName;
        System.out.println("Vehicle constructor called. Brand: " + brandName);
    }
}

// Child class: Car
class Car extends Vehicle {
    String model;
    double price;

    // Constructor 1: Calls another constructor in the same class using this()
    Car(String brandName) {
        this(brandName, "Unknown Model", 0.0); // Calls Constructor 2
        System.out.println("Car constructor with only brand called.");
    }

    // Constructor 2: Calls parent constructor using super()
    Car(String brandName, String model, double price) {
        super(brandName); // Calls Vehicle constructor
        this.model = model;
        this.price = price;
        System.out.println("Car constructor with brand, model, and price called.");
    }

    // Display method
    void displayInfo() {
        System.out.println("Brand: " + brandName);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        // Demonstrating constructor chaining
        Car car1 = new Car("Toyota");
        car1.displayInfo();

        System.out.println();

        Car car2 = new Car("Tesla", "Model S", 89999.99);
        car2.displayInfo();
    }
}
