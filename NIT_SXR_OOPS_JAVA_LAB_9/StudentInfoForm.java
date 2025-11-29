//  create a form titles " student Info " with
//    a-> labels for name , gnder , course
//    b-> A Text fileld for name 
//    c-> checkbox for gender 
//    d-> a drop down for course selection
//    e->  a button labelled submit
//    f->  use flow layout 
//    g->  a multiline text area for comments
//    h->  a list showing hobbes
//    i-> a horizontal scroll bar and vertical scroll bar


import java.awt.*;
// import java.awt.event.*;

public class StudentInfoForm extends Frame {

    public StudentInfoForm() {

        // Setting Frame Title
        setTitle("Student Info");

        // Using Flow Layout
        setLayout(new FlowLayout());

        // Labels
        Label nameLabel = new Label("Name:");
        Label genderLabel = new Label("Gender:");
        Label courseLabel = new Label("Course:");
        Label hobbiesLabel = new Label("Hobbies:");
        Label commentsLabel = new Label("Comments:");

        // Text Field
        TextField nameField = new TextField(20);

        // Checkboxes for Gender
        Checkbox male = new Checkbox("Male");
        Checkbox female = new Checkbox("Female");

        // Drop-down Choice for Courses
        Choice courseChoice = new Choice();
        courseChoice.add("B.Tech");
        courseChoice.add("B.Sc");
        courseChoice.add("B.Com");
        courseChoice.add("BA");

        // List for Hobbies
        List hobbyList = new List(4, true); // Multi-select
        hobbyList.add("Reading");
        hobbyList.add("Sports");
        hobbyList.add("Music");
        hobbyList.add("Traveling");

        // Multi-line Text Area
        TextArea commentsArea = new TextArea(5, 25);

        // Scrollbars
        Scrollbar hScroll = new Scrollbar(Scrollbar.HORIZONTAL, 0, 10, 0, 100);
        Scrollbar vScroll = new Scrollbar(Scrollbar.VERTICAL, 0, 10, 0, 100);

        // Submit Button
        Button submitBtn = new Button("Submit");

        // Adding components to Frame
        add(nameLabel);
        add(nameField);

        add(genderLabel);
        add(male);
        add(female);

        add(courseLabel);
        add(courseChoice);

        add(hobbiesLabel);
        add(hobbyList);

        add(commentsLabel);
        add(commentsArea);

        add(hScroll);
        add(vScroll);

        add(submitBtn);

        // Window Closing Event
        // addWindowListener(new WindowAdapter() {
        //     public void windowClosing(WindowEvent e) {
        //         dispose();
        //     }
        // });

        setSize(400, 500);
        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentInfoForm();
    }
}
