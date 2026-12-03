package AWT.controls;

import java.awt.*;
import java.awt.event.*;

public class TextFieldDemo extends Frame implements ActionListener {
    TextField name;
    TextField pass;

    public TextFieldDemo() {
        setLayout(new FlowLayout());
        Label nameP = new Label("Name: ", Label.RIGHT);
        Label passP = new Label("Password: ", Label.RIGHT);
        name = new TextField(12);
        pass = new TextField(8);
        pass.setEchoChar('*');
        add(nameP);
        add(name);
        add(passP);
        add(pass);
        name.addActionListener(this);
        pass.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        repaint();
    }

    public void paint(Graphics g) {
        g.drawString("Name: " + name.getText(), 20, 100);
        g.drawString("Selected text in Name: " + name.getSelectedText(), 20, 120);
        g.drawString("Password: " + pass.getText(), 20, 140);
    }

    public static void main(String[] args) {
        TextFieldDemo appwin = new TextFieldDemo();
        appwin.setSize(new Dimension(380, 180));
        appwin.setTitle("TextField Demo");
        appwin.setVisible(true);
    }
}