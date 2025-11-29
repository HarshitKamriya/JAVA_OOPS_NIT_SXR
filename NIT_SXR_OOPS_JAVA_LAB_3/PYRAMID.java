//WAP to print half inverted pyramid
import java.util.*;
public class PYRAMID{
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the height of pyramid");
        int height= s.nextInt();
        for (int i = height; i>=1; i-- ){
            for (int j =1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
    }
}
