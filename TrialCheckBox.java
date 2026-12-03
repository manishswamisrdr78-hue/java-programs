import java.awt.Frame;
import java.awt.Checkbox;
import java.awt.Label;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;


public class TrialCheckBox implements ItemListener{
    private Checkbox cbCricket, cbFootball, cbTabletennis, cbHocky;
    private Label messagLabel;
    private String text = "";

    public TrialCheckBox(){
        Frame frame = new Frame();
        Font font = new Font("SansSerif", Font.BOLD, 12);

        cbCricket = new Checkbox("Cricket");
        cbFootball = new Checkbox("FootBall");
        cbTabletennis = new Checkbox("TableTennis");
        cbHocky = new Checkbox("Hocky");
        messagLabel = new Label();

        cbCricket.setBounds(30, 70, 200, 60);
        cbFootball.setBounds(30, 140, 200, 60);
        cbTabletennis.setBounds(30, 210, 200, 60);
        cbHocky.setBounds(30, 280, 280, 60);
        messagLabel.setBounds(30, 350, 200, 130);

        cbCricket.setFont(font);
        cbFootball.setFont(font);
        cbTabletennis.setFont(font);
        cbHocky.setFont(font);


        frame.add(cbCricket);
        frame.add(cbFootball);
        frame.add(cbTabletennis);
        frame.add(cbHocky);
        frame.add(messagLabel);

        cbCricket.addItemListener(this);
        cbFootball.addItemListener(this);
        cbTabletennis.addItemListener(this);
        cbHocky.addItemListener(this);
        
        frame.setSize(500,450);
        frame.setVisible(true);

    }


    public static void main(String[] args) {
        new TrialCheckBox();
    }


    @Override 
    public void itemStateChanged(ItemEvent e){
        text = "";
        text += "Hobbies : ";
        text += " Cricket : " + cbCricket.getState();
        text += " FootBall : " + cbFootball.getState();
        text += " TableTennis : " + cbTabletennis.getState();
        text += " Hockey : " + cbHocky.getState();
        messagLabel.setText(text);
    }
}
