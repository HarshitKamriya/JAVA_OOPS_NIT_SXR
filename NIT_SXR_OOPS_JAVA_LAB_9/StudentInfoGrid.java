// design a GUI for student info form that includes
//  a-> present details(Name, Gender, Branch)
//  b-> area of interests 
//  c-> list of skills ( multiple students)
//  d-> text area for address
//  e-> a button labeled "student"
//  f-> use grid layout


import java.awt.*;
import java.awt.event.*;

public class StudentInfoGrid extends Frame {

    public StudentInfoGrid() {

        setTitle("Student Info Form");

        // Using GridLayout
        setLayout(new GridLayout(6, 2, 10, 10));

        // Components
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField(20);

        Label genderLabel = new Label("Gender:");
        Panel genderPanel = new Panel();
        Checkbox male = new Checkbox("Male");
        Checkbox female = new Checkbox("Female");
        genderPanel.add(male);
        genderPanel.add(female);

        Label branchLabel = new Label("Branch:");
        Choice branchChoice = new Choice();
        branchChoice.add("CSE");
        branchChoice.add("ECE");
        branchChoice.add("MECH");
        branchChoice.add("CIVIL");

        Label interestLabel = new Label("Area of Interests:");
        List interestList = new List(4, true);
        interestList.add("AI");
        interestList.add("Web Development");
        interestList.add("Cyber Security");
        interestList.add("Data Science");

        Label skillsLabel = new Label("Skills:");
        List skillList = new List(5, true);
        skillList.add("Java");
        skillList.add("Python");
        skillList.add("HTML");
        skillList.add("CSS");
        skillList.add("C++");

        Label addressLabel = new Label("Address:");
        TextArea addressArea = new TextArea(3, 20);

        Button studentButton = new Button("Student");
        studentButton.addActionListener(e->dispose());

        // Adding components in Grid order
        add(nameLabel);
        add(nameField);
        add(genderLabel);
        add(genderPanel);
        add(branchLabel);
        add(branchChoice);
        add(interestLabel);
        add(interestList);
        add(skillsLabel);
        add(skillList);
        add(addressLabel);
        add(addressArea);
        add(new Label(""));
        add(studentButton);

        // Closing window properly

        setSize(400, 400);
        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentInfoGrid();
    }
}
