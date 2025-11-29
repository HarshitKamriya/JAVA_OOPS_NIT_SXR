//Create an abstract class Greeting with a method Greeting with a method sayHello()In main method create an anonymous class implementing Greeting to display a greeting message
abstract class Greeting {
    abstract void sayHello();
}

public class Main4 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");

        // Anonymous inner class implementing Greeting
        Greeting g = new Greeting() {
            @Override
            void sayHello() {
                System.out.println("Hello! Welcome to OOPS with Java 🚀");
            }
        };
        g.sayHello();
    }
}
