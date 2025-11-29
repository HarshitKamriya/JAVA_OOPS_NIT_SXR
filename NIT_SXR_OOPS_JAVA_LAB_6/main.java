//Create a functional interface operation with method perform (inta,intb),Use Lambda expression to implement A)Addition B) Subtraction C)Multiplication
@FunctionalInterface
interface Operation {
    int perform(int a, int b);
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Operation add = (a, b) -> a + b;
        Operation subtract = (a, b) -> a - b;
        Operation multiply = (a, b) -> a * b;
        int x = 10, y = 5;
        System.out.println("Addition: " + add.perform(x, y));         
        System.out.println("Subtraction: " + subtract.perform(x, y)); 
        System.out.println("Multiplication: " + multiply.perform(x, y)); 
    }
}
