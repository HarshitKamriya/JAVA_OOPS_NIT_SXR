// Demonstrate the use of super keyword in the context of inheritence
// Parent class
class Animal {
    String name = "Animal";
    Animal() {
        System.out.println("Animal constructor called");
    }
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    String name = "Dog";
    Dog() {
        super(); 
        System.out.println("Dog constructor called");
    }

    void sound() {
        super.sound(); 
        System.out.println("Dog barks");
    }

    void printNames() {
        System.out.println("Child name: " + name);
        System.out.println("Parent name: " + super.name);
    }
}

public class SS {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Dog dog = new Dog();
        dog.sound();
        dog.printNames();
    }
}
