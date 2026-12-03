import java.awt.Frame;
import java.awt.Button;






public class  MyButton{
        public MyButton () {

            Frame frame = new Frame("AWT Frame and Button");

            Button button = new Button("My First Button Is Here");
            button.setBounds(30, 50, 150, 50);

            frame.add(button);
            frame.setSize(300,300);
            frame.setLayout(null);
            frame.setVisible(true);

        }


        public static void main(String[] args) {
            new MyButton();
        }
}

