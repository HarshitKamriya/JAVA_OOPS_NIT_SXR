public class VarargsDemo {

    // Method that accepts variable number of integers
    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Main method
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        
        System.out.println("Sum of 10, 20: " + sum(10, 20));
        System.out.println("Sum of 5, 15, 25, 35: " + sum(5, 15, 25, 35));
        System.out.println("Sum of no numbers: " + sum()); // Passing 0 arguments

        // Display a message
        System.out.println("Varargs demonstration completed!");
    }
}
