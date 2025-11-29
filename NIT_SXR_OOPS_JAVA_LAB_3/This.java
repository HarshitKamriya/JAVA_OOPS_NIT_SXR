//WAp to demonstarte the use of this keyword
public class This {
    private String name;
    private int age;
    public This(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void display() {
        System.out.println("Name: " + this.name); 
        System.out.println("Age: " + this.age);
    }
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        This obj = new This("Alice", 25);
        obj.display();
    }
}
