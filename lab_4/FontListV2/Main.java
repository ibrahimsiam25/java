import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Font Viewer");
        
       FontListV2 panel = new FontListV2();   
        frame.setContentPane(panel);      


        frame.setSize(500, 800); 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
