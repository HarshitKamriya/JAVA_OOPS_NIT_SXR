//Wap to print factorial of a no
import java.util.*;
public class fact{
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
         Scanner s = new Scanner(System.in);
         System.out.println("Enter the no to calculate factorial(only popsitive entries are aloud)");
         int n= s.nextInt();
         int a=1;
         for (int i = 1; i <=n; i++) {
            a=a*i;
             
         }
         System.out.println("Factorial is:" +a);
    }
}
