//Wap to print fibonacci series upto n terms
import java.util.*;
public class fibo{
    public static void main(String[] args){
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the no of terms you want to print");
        int n= s.nextInt();
        int n1=0,n2=1,n3;
        for (int i = 0; i < n; i++) {
            System.out.print(n1+"");
            n3=n1+n2;
            n1=n2;
            n2=n3;
        }
    }
}