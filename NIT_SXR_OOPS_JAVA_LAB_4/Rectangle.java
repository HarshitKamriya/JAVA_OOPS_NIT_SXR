
//-use constructor with "this " keyword to initialize value
// add a method calculateArea() that returns area
//In main cfreate two objects and prrint the result
// display a string on the screen
public class Rectangle {
    private int length;
    private int breadth;
    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    public int calculateArea() {
        return this.length * this.breadth;
    }
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Rectangle rect1 = new Rectangle(10, 5);
        Rectangle rect2 = new Rectangle(7, 3);
        System.out.println("Area of Rectangle 1: " + rect1.calculateArea());
        System.out.println("Area of Rectangle 2: " + rect2.calculateArea());
        System.out.println("Rectangle area calculation completed!");
    }
}

