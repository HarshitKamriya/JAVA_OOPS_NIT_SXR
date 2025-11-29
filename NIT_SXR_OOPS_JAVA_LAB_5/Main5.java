//Create a final class with a method showRules() Show that it cannot be extended
// Final class
final class Rules {
    void showRules() {
        System.out.println("1.will throw error");
        
    }
}
class Constitution extends Rules {
    System.out.println("1.will throw error");
}

public class Main5 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Rules r = new Rules();
        r.showRules();
    }
}
