//Create a subclass Student that exytends Person and implements getrole() to return "Student" Add a final variable StudentID initialised via the constructor
// Base class Person
class Person {
    private String name;
    public Person(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public String getRole() {
        return "Person";
    }
}
class Student extends Person {
    private final String studentID;
    public Student(String name, String studentID) {
        super(name);
        this.studentID = studentID;
    }
    @Override
    public String getRole() {
        return "Student";
    }
    public String getStudentID() {
        return studentID;
    }
}
public class Main2 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Student student = new Student("Vansh", "2024BITE039");
        System.out.println("Name: " + student.getName());
        System.out.println("Role: " + student.getRole());
        System.out.println("Student ID: " + student.getStudentID());
    }
}
