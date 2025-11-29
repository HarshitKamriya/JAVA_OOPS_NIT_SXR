//Inside Student Class, create an inner class Course with a private String courseName,that prints "Student <name> is enrolled in <courseName>.Show how the inner class can access private and protected fields of the outer class."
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
    protected String major;  // protected field for demonstration

    public Student(String name, String studentID, String major) {
        super(name);
        this.studentID = studentID;
        this.major = major;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public String getStudentID() {
        return studentID;
    }
    class Course {
        private String courseName;

        public Course(String courseName) {
            this.courseName = courseName;
        }

        public void printEnrollment() {
            // Access private and protected fields of outer class
            System.out.println("Student " + getName() + " is enrolled in " + courseName + ".");
            System.out.println("Student ID: " + studentID);
            System.out.println("Major: " + major);
        }
    }
}
public class Main3 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Student student = new Student("Harshit", "2024BITE037", "INFORMATION TECHNOLOGY");
        System.out.println("Name: " + student.getName());
        System.out.println("Role: " + student.getRole());
        System.out.println("Student ID: " + student.getStudentID());
        Student.Course course = student.new Course("Mathematics");
        course.printEnrollment();
    }
}
