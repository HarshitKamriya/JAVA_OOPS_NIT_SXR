

import java.util.Scanner;

// Custom Exception (optional, can use built-in Exception too)
class AgeNotValidException extends Exception {
    public AgeNotValidException(String message) {
        super(message);
    }
}

public class Main3 {

    // Method that validates age
    static void ageValidator(int age) throws AgeNotValidException {
        if (age < 18) {
            // Throwing an exception if age is less than 18
            throw new AgeNotValidException("Age must be 18 or older. You entered: " + age);
        } else {
            System.out.println("Age is valid: " + age);
        }
    }

    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {
            // Calling ageValidator which may throw an exception
            ageValidator(age);
        } catch (AgeNotValidException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Program ended.");
        }
    }
}
