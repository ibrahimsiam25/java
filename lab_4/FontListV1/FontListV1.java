import javax.swing.JPanel;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.Color;


public class FontListV1 extends JPanel {

    @Override
    public void paint(Graphics g) {

        String[] families = Toolkit.getDefaultToolkit().getFontList();

        for (int f = 0; f < families.length; f++) {  

            Font font = new Font(families[f], Font.BOLD, 18);  
            g.setFont(font); 
			g.setColor(Color.RED);
            String name = families[f];
            g.drawString(name, 20, (f*2 +1) * 20);   
        }
    }
}
