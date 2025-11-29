//Create an abstract class phone with abstract method greetMsg(),Use an Anonymous class to create an iphone object
abstract class Device {
    abstract void greetMsg();
    public void say(){
        System.out.println("hello");
    }
}

public class DeviceDemo {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Device iphone = new Device() {
            @Override
            void greetMsg() {
                System.out.println("Welcome to iPhone!");
            }
        };
        iphone.greetMsg(); 
        iphone.say();
    }
}

