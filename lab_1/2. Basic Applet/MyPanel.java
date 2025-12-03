import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

class MyPanel extends JPanel {

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.BLACK);    
        g.drawString("Hello Java", 100, 100); 
    }
}
