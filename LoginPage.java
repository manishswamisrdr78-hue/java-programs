
import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawRoundRect(60, 50, 270, 330,30,30);
        g.drawOval(140, 60, 100,100);
        g.setColor(new Color(30, 100, 180));
        g.fillOval(140, 60, 100,100);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString("CCS", 165, 110);


        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Cmabridge College Sardarshahar", 70, 190);
        g.drawString("Student Name :", 70, 240);
        g.drawRect(200, 225, 80, 15);

        g.drawString("Password :", 70, 270);
        g.drawRect(200, 260, 80, 15);


        g.drawString("If you don't have an Account", 70, 345);

        
        
        g.setColor(Color.red);
        g.fillRoundRect(150,300,80,20,10,10);
        g.setColor(Color.white);
        g.drawString("Login", 165, 315);
        

        
        

        
        g.setColor(Color.black);
        g.fillRoundRect(95,350,165,20,10,10);
        g.setColor(Color.CYAN);
        g.drawString("Create New Account", 100, 365);

       

    }


    

    public static void main(String[] args) {
        JFrame f = new JFrame("Making Login Page.");

        f.add(new LoginPage());
        f.setSize(400, 500);
        f.setResizable(false);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
