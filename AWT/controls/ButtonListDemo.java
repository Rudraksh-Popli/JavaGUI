package AWT.controls;

import java.awt.*;
import java.awt.event.*;

public class ButtonListDemo extends Frame implements ActionListener {
    String msg = "";
    Button[] blist = new Button[3];

    public ButtonListDemo() {
        setLayout(new FlowLayout());
        Button yes = new Button("Yes");
        Button no = new Button("No");
        Button maybe = new Button("Undecided");
//        yes.setActionCommand("Yehaw");
        blist[0] = (Button) add(yes);
        blist[1] = (Button) add(no);
        blist[2] = (Button) add(maybe);
        for (int i = 0; i < 3; i++) {
            blist[i].addActionListener(this);
        }
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        for (int i = 0; i < 3; i++) {
            if (ae.getSource() == blist[i]) {
                msg = "You pressed " + blist[i].getLabel() + ".";
//                msg = "You pressed " + blist[i].getActionCommand() + ".";
            }
        }
        repaint();
    }

    public void paint(Graphics g) {
        g.drawString(msg, 20, 100);
    }

    public static void main(String[] args) {
        ButtonListDemo appwin = new ButtonListDemo();
        appwin.setSize(new Dimension(250, 150));
        appwin.setTitle("Button List Demo");
        appwin.setVisible(true);
    }
}