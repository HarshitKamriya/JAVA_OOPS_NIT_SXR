/* Creaate a Student class with private fields name ,marks[]
  -Use two constructors,one with name as parameter and other having name and marks 
  -Add getters and setters 
  -Add a method to calculate average of entered marks*/
  public class Student {
    private String name;
    private int[] marks;
    public Student(String name) {
        this.name = name;
    }
    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int[] getMarks() {
        return marks;
    }
    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    public double calculateAverage() {
        if (marks == null || marks.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Student student1 = new Student("Harshit");
        student1.setMarks(new int[]{85, 90, 78});
        Student student2 = new Student("Piyush", new int[]{75, 80, 88, 92});
        System.out.println("Student: " + student1.getName());
        System.out.println("Average Marks: " + student1.calculateAverage());
        System.out.println("Student: " + student2.getName());
        System.out.println("Average Marks: " + student2.calculateAverage());
    }
}
