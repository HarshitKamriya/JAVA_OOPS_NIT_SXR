//WAP to demonstrate the concept of constructors and constructor overloading
public class Constructor {
    private String name;
    private int age;
    public Constructor() {
        this.name = "Unknown";
        this.age = 0;
        System.out.println("Default constructor called");
    }
    public Constructor(String name) {
        this.name = name;
        this.age = 0;
        System.out.println("Constructor with one parameter called");
    }
    public Constructor(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Constructor with two parameters called");
    }
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Constructor obj1 = new Constructor();
        obj1.display();
        Constructor obj2 = new Constructor("Alice");
        obj2.display();
        Constructor obj3 = new Constructor("Bob", 30);
        obj3.display();
    }
}
