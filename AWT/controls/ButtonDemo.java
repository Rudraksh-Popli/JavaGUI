package AWT.controls;

import java.awt.*;
import java.awt.event.*;

//public class ButtonDemo extends Frame implements ActionListener {
public class ButtonDemo extends Frame {
    String msg = "";
    Button yes;
    Button no;
    Button maybe;

    public ButtonDemo() {
        setLayout(new FlowLayout());
        yes = new Button("Yes");
        no = new Button("No");
        maybe = new Button("Undecided");
        add(yes);
        add(no);
        add(maybe);
        yes.addActionListener((ae) -> {
            msg = "You pressed " + ae.getActionCommand() + ".";
            repaint();
        });
        no.addActionListener((ae) -> {
            msg = "You pressed " + ae.getActionCommand() + ".";
            repaint();
        });
        maybe.addActionListener((ae) -> {
            msg = "You pressed " + ae.getActionCommand() + ".";
            repaint();
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

//    public void actionPerformed(ActionEvent ae) {
//        String str = ae.getActionCommand();
//        if (str.equals("Yes")) {
//            msg = "You pressed Yes.";
//        } else if (str.equals("No")) {
//            msg = "You pressed No.";
//        } else {
//            msg = "You pressed Undecided.";
//        }
//        repaint();
//    }

    public void paint(Graphics g) {
        g.drawString(msg, 20, 100);
    }

    public static void main(String[] args) {
        ButtonDemo appwin = new ButtonDemo();
        appwin.setSize(new Dimension(250, 150));
        appwin.setTitle("Button Demo");
        appwin.setVisible(true);
    }
}