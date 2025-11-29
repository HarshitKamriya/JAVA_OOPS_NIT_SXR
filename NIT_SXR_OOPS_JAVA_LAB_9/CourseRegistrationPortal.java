// Create a GUI Layout for an online course registration portal, It should include 
//  a-> student info  Name , Email, Mobile
//  b-> Course selection (List)
//  c-> Study mode (checkbox for online/offilne)
//  d-> a scroll bar ( for course duration in weeks)
//  e-> a button to register


import java.awt.*;
// import java.awt.event.*;

public class CourseRegistrationPortal extends Frame {

    public CourseRegistrationPortal() {

        setTitle("Online Course Registration Portal");

        // Using GridLayout: 6 rows, 2 columns
        setLayout(new GridLayout(6, 2, 10, 10));

        // Student Info
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField(20);

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField(20);

        Label mobileLabel = new Label("Mobile:");
        TextField mobileField = new TextField(20);

        // Course Selection
        Label courseLabel = new Label("Select Course:");
        List courseList = new List(5, false); // single selection
        courseList.add("Java Programming");
        courseList.add("Python Programming");
        courseList.add("Web Development");
        courseList.add("Data Science");
        courseList.add("AI & ML");

        // Study Mode
        Label modeLabel = new Label("Study Mode:");
        Panel modePanel = new Panel();
        Checkbox online = new Checkbox("Online");
        Checkbox offline = new Checkbox("Offline");
        modePanel.add(online);
        modePanel.add(offline);

        // Course Duration Scrollbar
        Label durationLabel = new Label("Course Duration (Weeks):");
        Scrollbar durationScroll = new Scrollbar(Scrollbar.HORIZONTAL, 4, 1, 1, 13);
        // Default 4 weeks, min=1, max=12, visible amount=1

        // Register Button
        Button registerButton = new Button("Register");

        // Adding Components
        add(nameLabel);
        add(nameField);
        add(emailLabel);
        add(emailField);
        add(mobileLabel);
        add(mobileField);
        add(courseLabel);
        add(courseList);
        add(modeLabel);
        add(modePanel);
        add(durationLabel);
        add(durationScroll);
        add(new Label(""));
        add(registerButton);

        // Window Closing
        // addWindowListener(new WindowAdapter() {
        //     public void windowClosing(WindowEvent e) {
        //         dispose();
        //     }
        // });

        setSize(400, 350);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CourseRegistrationPortal();
    }
}
