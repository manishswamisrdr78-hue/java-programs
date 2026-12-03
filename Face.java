
import javax.swing.*;
import java.awt.*;

public class Face extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawOval(40,40,120,150);         //Head
        
        g.drawOval(57,75,30,20);           //Lefteye
        g.drawOval(110, 75, 30, 20);        //Right eye
        g.setColor(Color.red);
        g.fillOval(68,81,10,10);            //pupil(Left)
        g.fillOval(121,81,10,10);           //pupil(Right)
        g.drawOval( 85,100,30,30);          //nose
       
        g.drawOval(25,92,15,30);              //left ear 
        g.drawOval(160,92,15,30);             //right ear


        g.setColor(Color.yellow);
        g.fillOval(25,92,15,30);
        g.fillOval(160,92,15,30);
        g.setColor(Color.pink);
        g.fillOval(85,100,30,30);
        



       
         
        g.setColor(Color.red);
         g.fillArc(60,125,80,40,180,180);       //mouth\


         g.drawLine(40,40,121,151);
        
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Drawing Face");

        f.add(new Face());
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
