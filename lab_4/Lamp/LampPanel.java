import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class LampPanel extends JPanel {
    @Override
    public void paint(Graphics g) {
   
 
        g.setColor(Color.YELLOW);
        g.fillOval(50, 50, 300, 100);
        g.setColor(Color.BLACK);
        g.drawOval(50, 50, 300, 100);
		
		
		g.setColor(Color.BLACK);
        g.drawLine(50, 100, 5, 300);  
        g.drawLine(350, 100, 395, 300); 

        
        g.setColor(Color.BLACK);
        g.drawArc(5, 250, 390, 100, 0, -180); 
        
        // left oval 
        g.setColor(Color.YELLOW);
        g.fillOval(30, 180, 80, 90);
        g.setColor(Color.BLACK);
        g.drawOval(30, 180, 80, 90);
        
        //  center oval
        g.setColor(Color.YELLOW);
        g.fillOval(150, 180, 100, 140);
        g.setColor(Color.BLACK);
        g.drawOval(150, 180, 100, 140);
        
        // right oval
        g.setColor(Color.YELLOW);
        g.fillOval(290, 180, 80, 90);
        g.setColor(Color.BLACK);
        g.drawOval(290, 180, 80, 90);
        
         // above base
        g.setColor(Color.BLACK);
        g.drawLine(190, 350, 170, 480); 
        g.drawLine(210, 350, 230, 480); 
        
        //base
        g.setColor(Color.WHITE);
        g.fillRect(100, 480, 200, 25);
        g.setColor(Color.BLACK);
        g.drawRect(100, 480, 200, 25);	
    }
}