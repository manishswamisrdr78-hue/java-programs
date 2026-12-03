import javax.swing.*;
import java.awt.*;

public class MyMenuBar {


    public MyMenuBar () {

        Frame frame = new Frame("Menu abd Menu Bars");

        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        Menu EditMenu = new Menu("Edit");
        Menu PasteMenu = new Menu("Paste");

        MenuItem item1 = new MenuItem("New");
        MenuItem item2 = new MenuItem("Open");
        MenuItem item3 = new MenuItem("Save");
        MenuItem item4 = new MenuItem("Save As");
        MenuItem item5 = new MenuItem("Exit");
        MenuItem item6 = new MenuItem("Cut");
        MenuItem item7 = new MenuItem("Copy");
        MenuItem item8 = new MenuItem("Plain Text Paste");
        MenuItem item9 = new MenuItem("Formatted Text Paste");

        PasteMenu.add(item8);
        PasteMenu.add(item9);

        fileMenu.add(item1);
        fileMenu.add(item2);
        fileMenu.add(item3);
        fileMenu.add(item4);
        fileMenu.add(item5);

        EditMenu.add(item6);
        EditMenu.add(item7);
        EditMenu.add(PasteMenu);

        menuBar.add(fileMenu);
        menuBar.add(EditMenu);

        frame.setMenuBar(menuBar);
        frame.setSize(400,150);
        frame.setLayout(null);
        frame.setVisible(true);

        item2.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.showOpenDialog(null);
        });
    }

    public static void main(String[] args) {
                new MyMenuBar();
        
    }
}