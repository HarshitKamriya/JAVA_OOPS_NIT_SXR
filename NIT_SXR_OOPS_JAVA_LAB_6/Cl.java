//Illustrate how interface and class can inherited in a class
interface Printable {
    void print();
}
class Machine {
    void start() {
        System.out.println("Machine started");
    }
}
class Printer extends Machine implements Printable {
    @Override
    public void print() {
        System.out.println("Printing document");
    }
    void displayStatus() {
        System.out.println("Printer is ready");
    }
}
public class Cl {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Printer p = new Printer();
        p.start();          
        p.print();          
        p.displayStatus();  
    }
}
