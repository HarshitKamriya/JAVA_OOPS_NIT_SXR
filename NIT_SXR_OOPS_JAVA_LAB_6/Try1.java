//Illustrate how exceptions are handled in java 1)try catch 2)try multiple catch
public class Try1{
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);   
            int result = 10 / 0;          
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught: " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception caught: " + e);
        }
        System.out.println("Program continues after multiple catch.");
    }
}
