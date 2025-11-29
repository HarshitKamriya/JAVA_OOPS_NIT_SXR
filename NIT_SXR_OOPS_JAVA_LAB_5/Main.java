//Create an abstract class person with a protected string name field,An abstract method string,getRole(),A final method printName() that prints the persons name
abstract class Person {
    protected String name; 
    public Person(String name) {
        this.name = name;
    }
    public abstract String getRole();
    public final void printName() {
        System.out.println("Name: " + name);
    }
}
class Student extends Person {
    public Student(String name) {
        super(name); 
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Person person = new Student("Vansh");
        person.printName();                           
        System.out.println("Role: " + person.getRole()); 
    }
}
