//Illustrate how exceptions are handled in java 1)try catch 2)try multiple catch
public class Try {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        try {
            int result = 10 / 0;  // This throws ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e);
        }
        System.out.println("Program continues after try-catch.");
    }
}
