//WAP TO FIND ROOTS OF QUADRatic eqn
import java.util.*;
public class QE {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coefficient a");
        int a = sc.nextInt();
        if (a == 0) {
            System.out.println("It is not a quadratic equation");
            return;  
        }
        System.out.println("Enter the coefficient b");
        int b = sc.nextInt();
        System.out.println("Enter the coefficient c");
        int c = sc.nextInt();
        double D = b * b - 4 * a * c;
        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2.0 * a);
            double root2 = (-b - Math.sqrt(D)) / (2.0 * a);
            System.out.println("Roots are real and different:");
            System.out.println("Root 1 = " + root1);
            System.out.println("Root 2 = " + root2);
        } else if (D == 0) {
            double root = -b / (2.0 * a);
            System.out.println("Roots are real and equal:");
            System.out.println("Root = " + root);
        } else {
            double realPart = -b / (2.0 * a);
            double imaginaryPart = Math.sqrt(-D) / (2.0 * a);
            System.out.println("Roots are complex and different:");
            System.out.println("Root 1 = " + realPart + " + " + imaginaryPart + "i");
            System.out.println("Root 2 = " + realPart + " - " + imaginaryPart + "i");
        }
    }
}
