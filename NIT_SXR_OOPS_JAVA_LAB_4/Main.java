import java.util.Scanner;

class Main{

public static void main(String[] args) {
    System.out.println("Name : Harshit Kamriya");
    System.out.println("Enrollement:  2024BITE037");
    Scanner sc  = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    try{
        int c = a/b;
    }
    catch (ArithmeticException e){
        System.out.println(e);
    }
}
}