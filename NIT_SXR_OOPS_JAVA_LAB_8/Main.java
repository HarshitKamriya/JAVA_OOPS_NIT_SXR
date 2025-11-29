import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);

        try {
            // Taking input from user
            System.out.print("Enter numerator: ");
            int numerator = sc.nextInt();

            System.out.print("Enter denominator: ");
            int denominator = sc.nextInt();

            // Performing division
            int result = numerator / denominator;

            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        } catch (Exception e) {
            System.out.println("Error: Invalid input!");
        } finally {
            sc.close();
            System.out.println("Program ended.");
        }
    }
}
