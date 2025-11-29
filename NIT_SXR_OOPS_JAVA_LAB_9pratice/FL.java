// package OOPS WITH JAVA.LAB9_PRATICE;

import java.awt.*;

public class FL {
    FL(){
        Frame f = new Frame();
        // f.setLayout(new BorderLayout(20,20));
        // f.setLayout(new FlowLayout(FlowLayout.RIGHT));
        // f.setLayout(new GridLayout(3,3));
        Button b = new Button("b1");
        Button b1 = new Button("b2");
        Button b2 = new Button("b3");
        Button b3 = new Button("b4");
        Button b4 = new Button("b5");
        f.add(b);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.setSize(300,300);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new FL();
    }
}
