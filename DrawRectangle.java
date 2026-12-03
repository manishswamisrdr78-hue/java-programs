
import javax.swing.*;
import java.awt.*;

public class DrawRectangle extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawRect(50, 50, 200, 200);
        g.setColor(Color.green);
        g.fillRect(50, 50, 200, 200);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Drawing Rectangle");

        f.add(new DrawRectangle());
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
