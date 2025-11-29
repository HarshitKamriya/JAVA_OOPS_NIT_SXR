// Interface definition
interface Greeting {
    void sayHello();
}

// Main class
public class Main3 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");

        // Anonymous inner class implementing Greeting interface
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello! This is an anonymous inner class in action.");
            }
        };

        // Calling the implemented method
        greet.sayHello();
    }
}
