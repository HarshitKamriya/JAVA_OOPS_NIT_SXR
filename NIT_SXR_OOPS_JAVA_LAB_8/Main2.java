



import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);

        try {
            // Outer try block
            System.out.print("Enter numerator: ");
            int numerator = sc.nextInt();

            System.out.print("Enter denominator: ");
            int denominator = sc.nextInt();

            try {
                // Inner try block
                int result = numerator / denominator;
                System.out.println("Division Result: " + result);

                int[] arr = { 1, 2, 3, 4, 5 };
                System.out.print("Enter array index to access: ");
                int index = sc.nextInt();

                System.out.println("Element at index " + index + ": " + arr[index]);
            } catch (ArithmeticException e) {
                System.out.println("Inner Catch: Division by zero is not allowed!");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner Catch: Invalid array index!");
            }

        } catch (Exception e) {
            System.out.println("Outer Catch: Invalid input or unexpected error!");
        } finally {
            sc.close();
            System.out.println("Program ended.");
        }
    }
}
