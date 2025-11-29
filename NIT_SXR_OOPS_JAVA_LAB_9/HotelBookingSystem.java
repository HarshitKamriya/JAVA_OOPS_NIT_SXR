// Create a GUI for a  hotel booking system taht should contain
//   a->  Customer details Name , Phone , Email
//   b->  Room type ( check single , couble , delux)
//   c->  Check in and check out (text fields) 
//   d->  Amenities ( List of Components) - (Wifi, Breakfast, Parking etc)
//   e->  Text Area for additional service
//   a->  Buttons "Book" and "Reset"



import java.awt.*;
// import java.awt.event.*;

public class HotelBookingSystem extends Frame {

    public HotelBookingSystem() {

        setTitle("Hotel Booking System");

        // Grid Layout: 7 rows, 2 columns
        setLayout(new GridLayout(7, 2, 10, 10));

        // Customer Details
        Label nameLabel = new Label("Customer Name:");
        TextField nameField = new TextField(20);

        Label phoneLabel = new Label("Phone:");
        TextField phoneField = new TextField(20);

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField(20);

        // Room Type (Checkbox Group - only one selection allowed)
        Label roomTypeLabel = new Label("Room Type:");
        CheckboxGroup roomTypeGroup = new CheckboxGroup();
        Panel roomPanel = new Panel();
        roomPanel.add(new Checkbox("Single", roomTypeGroup, false));
        roomPanel.add(new Checkbox("Double", roomTypeGroup, false));
        roomPanel.add(new Checkbox("Deluxe", roomTypeGroup, false));

        // Check-in & Check-out
        Label checkInLabel = new Label("Check-In Date:");
        TextField checkInField = new TextField(20);

        Label checkOutLabel = new Label("Check-Out Date:");
        TextField checkOutField = new TextField(20);

        // Amenities (List)
        Label amenitiesLabel = new Label("Amenities:");
        List amenitiesList = new List(4, true);
        amenitiesList.add("WiFi");
        amenitiesList.add("Breakfast");
        amenitiesList.add("Parking");
        amenitiesList.add("Room Service");
        amenitiesList.add("Gym Access");

        // Additional Service Text Area
        Label additionalLabel = new Label("Additional Services:");
        TextArea additionalArea = new TextArea(3, 20);

        // Buttons
        Button bookButton = new Button("Book");
        Button resetButton = new Button("Reset");

        // Adding Components to Frame
        add(nameLabel);
        add(nameField);
        add(phoneLabel);
        add(phoneField);
        add(emailLabel);
        add(emailField);
        add(roomTypeLabel);
        add(roomPanel);
        add(checkInLabel);
        add(checkInField);
        add(checkOutLabel);
        add(checkOutField);
        add(amenitiesLabel);
        add(amenitiesList);
        add(additionalLabel);
        add(additionalArea);
        add(bookButton);
        add(resetButton);

        // Window Close Handling
        // addWindowListener(new WindowAdapter() {
        //     public void windowClosing(WindowEvent e) {
        //         dispose();
        //     }
        // });

        setSize(450, 450);
        setVisible(true);
    }

    public static void main(String[] args) {
        new HotelBookingSystem();
    }
}
