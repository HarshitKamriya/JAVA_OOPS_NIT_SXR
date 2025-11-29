// Base class: Shape
class Shape {

    // Overloaded method 1: Area of a circle
    double area(double radius) {
        return Math.PI * radius * radius;
    }

    // Overloaded method 2: Area of a rectangle
    double area(double length, double breadth) {
        return length * breadth;
    }

    // Generic method (can be overridden)
    double area() {
        System.out.println("Area of a generic shape.");
        return 0.0;
    }
}

// Subclass: Triangle
class Triangle extends Shape {
    double base;
    double height;

    // Constructor
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Overriding area() method
    @Override
    double area() {
        return 0.5 * base * height;
    }
}

// Main class to test
public class Main2 {
public static void main(String[] args) {
    System.out.println("Name : Harshit Kamriya");
    System.out.println("Enrollement:  2024BITE037");
      Shape shape = new Shape();

        System.out.println("Area of Circle (r=5): " + shape.area(5));
        System.out.println("Area of Rectangle (l=4, b=6): " + shape.area(4, 6));
}
}