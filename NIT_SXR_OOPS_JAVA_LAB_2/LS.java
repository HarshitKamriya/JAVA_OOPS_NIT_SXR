//wap to find largest and smallest element in an array
import java.util.*;
public class LS{
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        int L,S;
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        L=arr[0];
        S=arr[0];

        for (int i = 0; i < size; i++) {
            if(arr[0]<arr[i]){
                L=arr[i];
            }
            if(arr[0]>arr[i]){
                S=arr[i];
            }


        }
        System.out.println("Largest elemet" +L);
        System.out.println("Smallest elemet" +S);
    }
}
        
