 /*To calculate tax as per the given rules
    income range.   
    <250000.  0%
    250000-500000. 5%
    500000-1000000 20%
    >1000000.  30%. */
import java.util.*;

public class Tax{
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your income: ");
        double income = input.nextDouble();

        double tax = 0;

        if (income <= 250000) {
            tax = 0;
        } else if (income <= 500000) {
            tax = (income - 250000) * 0.05;
        } else if (income <= 1000000) {
            tax = (250000 * 0.05) + (income - 500000) * 0.20;
        } else {
            tax = (250000 * 0.05) + (500000* 0.20) + (income - 100000) * 0.30;
        }

        System.out.println("Your tax amount is:" +tax);
    }
}
