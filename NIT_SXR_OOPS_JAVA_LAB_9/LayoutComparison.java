//  userdestand and visulaize how flow layout , border layout  and grid layout arrange components

import java.awt.*;

public class LayoutComparison {

    public static void main(String[] args) {

        // ===== FLOW LAYOUT FRAME =====
        Frame flowFrame = new Frame("FlowLayout Example");
        flowFrame.setLayout(new FlowLayout());

        flowFrame.add(new Button("Button 1"));
        flowFrame.add(new Button("Button 2"));
        flowFrame.add(new Button("Button 3"));
        flowFrame.add(new Button("Button 4"));
        flowFrame.add(new Button("Button 5"));

        flowFrame.setSize(300, 150);
        flowFrame.setLocation(100, 100); // Positioning window on screen
        flowFrame.setVisible(true);

        // ===== BORDER LAYOUT FRAME =====
        Frame borderFrame = new Frame("BorderLayout Example");
        borderFrame.setLayout(new BorderLayout());

        borderFrame.add(new Button("NORTH"), BorderLayout.NORTH);
        borderFrame.add(new Button("SOUTH"), BorderLayout.SOUTH);
        borderFrame.add(new Button("EAST"), BorderLayout.EAST);
        borderFrame.add(new Button("WEST"), BorderLayout.WEST);
        borderFrame.add(new Button("CENTER"), BorderLayout.CENTER);

        borderFrame.setSize(300, 150);
        borderFrame.setLocation(450, 100);
        borderFrame.setVisible(true);

        // ===== GRID LAYOUT FRAME =====
        Frame gridFrame = new Frame("GridLayout Example");
        gridFrame.setLayout(new GridLayout(2, 3)); // 2 rows, 3 columns

        gridFrame.add(new Button("1"));
        gridFrame.add(new Button("2"));
        gridFrame.add(new Button("3"));
        gridFrame.add(new Button("4"));
        gridFrame.add(new Button("5"));
        gridFrame.add(new Button("6"));

        gridFrame.setSize(300, 150);
        gridFrame.setLocation(800, 100);
        gridFrame.setVisible(true);
    }
}
