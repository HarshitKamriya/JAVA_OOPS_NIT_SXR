import java.awt.*;




public class Demo extends Frame {

    Demo(){
        Button b = new Button("Hello Harshit");
        b.setBounds(30,80,50,50);
        add(b);
        setSize(300, 300);
        setVisible(true);   
        Checkbox c = new Checkbox("It",true); 
        add(c);
    }
    public static void main(String[] args) {
        // Demo d = new Demo();

        // Introduction to the frames
        // Frame f = new Frame();
        // f.setSize(500,500);
        // f.setLayout(null);
        // f.setBackground(Color.blue);
        // f.setVisible(true);



        // Setting up title of the frame
        // Frame f1 = new Frame("Hello Harshit");
        // f1.setVisible(true);


        // Frame f2 = new Frame(GraphicsConfiguration gc);
        // f2.setVisible(true);


        // GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        // GraphicsDevice gd = ge.getDefaultScreenDevice();
        // GraphicsConfiguration gc = gd.getDefaultConfiguration();

        // Frame f2 = new Frame(gc);
        // f2.setVisible(true);

        // Frame f3 = new Frame("Title",GraphicsConfiguration);

        // Panel p  = new  Panel();
        // f.add(p);
        // p.setSize(200,200);
        // p.setBackground(Color.red);


        // Frame f = new Frame();
        // Button b= new Button("Hello Harshit");
        // f.add(b);
        // f.setSize(500,500);
        // f.setLayout(null);
        // f.setBackground(Color.blue);
        // f.setVisible(true);
        Demo d = new Demo();
        
        // d.add(c);


        
    }
}
