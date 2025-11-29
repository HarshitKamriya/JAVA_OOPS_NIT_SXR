import java.util.InputMismatchException;
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Division
            System.out.print("Enter numerator: ");
            int numerator = sc.nextInt();

            System.out.print("Enter denominator: ");
            int denominator = sc.nextInt();

            int result = numerator / denominator;
            System.out.println("Result of division: " + result);

            // Step 2: Array access
            int[] numbers = { 10, 20, 30, 40, 50 };
            System.out.print("Enter array index to access (0 to 4): ");
            int index = sc.nextInt();

            System.out.println("Element at index " + index + ": " + numbers[index]);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index! Please use an index between 0 and 4.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integer values only!");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Program ended.");
        }
    }
}
