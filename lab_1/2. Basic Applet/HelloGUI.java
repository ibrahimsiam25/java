import java.awt.Color;
import javax.swing.JFrame;

public class HelloGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hello Java Frame");

        MyPanel panel = new MyPanel();   
        frame.setContentPane(panel);      

        frame.setSize(500, 300);
        frame.setBackground(Color.CYAN); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
