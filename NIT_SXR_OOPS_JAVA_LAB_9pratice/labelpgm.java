// package OOPS WITH JAVA.LAB9_PRATICE;
import java.awt.*;

public class labelpgm {
    public static void main(String[] args) {
        // Frame f = new Frame();
        // f.setLayout(null);
        // Label l = new Label("First Name");
        // Label l1 = new Label("Last Name");
        // l.setBounds(50,100,100,30);
        // l1.setBounds(100,200,100,30);
        // f.add(l);
        // f.add(l1);
        // f.setSize(300,300);
        // f.setBackground(Color.blue);
        // f.setVisible(true);


        // Text Field
        // TextField t = new TextField("Enter Name");
        // t.setBounds(50,100,200,200);
        // f.add(t);

        // TextArea
        // TextArea ta = new TextArea("Hellow Harshit",30,80,0);
        // ta.setBounds(50,50,100,200);
        // f.add(ta);


        // Lists 

        // List l = new List(3,true);
        // l.add("CSE");
        // l.add("IT");
        // l.add("ECE");
        // l.add("ME");
        // l.add("CE");

        // l.setBounds(50, 80, 100, 80);
        // f.add(l);

        // f.add(l);


        // Choice

        // Choice c = new Choice();
        // c.add("IT");
        // c.add("CSE");
        // c.add("ECE");
        // c.add("IT8");
        // c.setBounds(50,50,100,100);
        // f.add(c);


        // Scroll Bar
        // Scrollbar sb = new Scrollbar(Scrollbar.VERTICAL, 0, 20, 0, 100);
        // sb.setBounds(250, 50, 20, 100); // x, y, width, height

        // f.add(sb);



        // Layout Manager -> Components Ko kis fashion mai rakha jayai

        // // FlowLayout
        // Frame f = new Frame("FlowLayout Example");

        // // Set FlowLayout (default is center-aligned)
        // f.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));

        // // Add components
        // f.add(new Button("One"));
        // f.add(new Button("Two"));
        // f.add(new Button("Three"));
        // f.add(new Button("Four"));
        // f.add(new Button("Five"));

        // f.setSize(300, 200);
        // f.setVisible(true);


        // Frame f = new Frame("CardLayout Example");

        // // Create CardLayout and set it to the frame
        // CardLayout cl = new CardLayout();
        // f.setLayout(cl);

        // // Create cards (can be Panels or any Component)
        // Panel card1 = new Panel();
        // card1.add(new Label("This is Card 1"));

        // Panel card2 = new Panel();
        // card2.add(new Label("This is Card 2"));

        // Panel card3 = new Panel();
        // card3.add(new Label("This is Card 3"));

        // f.add("card1", card1);
        // f.add("card2", card2);
        // f.add("card3", card3);

        // // Set frame properties
        // f.setSize(300, 200);
        // f.setVisible(true);

        // // Show a specific card (e.g., card2)
        // // cl.show(f, "card2");




        Frame f = new Frame("CardLayout Example");

        // Create CardLayout and set it to a Panel
        CardLayout cl = new CardLayout();
        Panel cardPanel = new Panel();
        cardPanel.setLayout(cl);

        // Create individual cards
        Panel card1 = new Panel();
        card1.add(new Label("This is Card 1"));

        Panel card2 = new Panel();
        card2.add(new Label("This is Card 2"));

        Panel card3 = new Panel();
        card3.add(new Label("This is Card 3"));

        cardPanel.add("card1", card1);
        cardPanel.add("card2", card2);
        cardPanel.add("card3", card3);

        // Create control buttons
        Button nextBtn = new Button("Next");
        Button prevBtn = new Button("Previous");

        // Add action listeners to switch cards
        nextBtn.addActionListener(e -> cl.next(cardPanel));
        prevBtn.addActionListener(e -> cl.previous(cardPanel));

        // Layout the frame
        f.setLayout(new BorderLayout());
        f.add(cardPanel, BorderLayout.CENTER);

        Panel controlPanel = new Panel();
        controlPanel.add(prevBtn);
        controlPanel.add(nextBtn);
        f.add(controlPanel, BorderLayout.SOUTH);

        f.setSize(400, 200);
        f.setVisible(true);

        // Handle window close
        // f.addWindowListener(new WindowAdapter() {
        //     public void windowClosing(WindowEvent e) {
        //         f.dispose();
        //     }
        // });


    }
}
