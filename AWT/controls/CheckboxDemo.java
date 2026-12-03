package AWT.controls;

import java.awt.*;
import java.awt.event.*;

//public class CheckboxDemo extends Frame implements ItemListener {
public class CheckboxDemo extends Frame {
    String msg = "";
    Checkbox windows;
    Checkbox android;
    Checkbox linux;
    Checkbox macOS;
    Checkbox iOS;

    public CheckboxDemo() {
        setLayout(new FlowLayout());
        windows = new Checkbox("Windows", true);
        android = new Checkbox("Android");
        linux = new Checkbox("Linux");
        macOS = new Checkbox("MacOS");
        iOS = new Checkbox("iOS");
        add(windows);
        add(android);
        add(linux);
        add(macOS);
        add(iOS);
        windows.addItemListener((ie) -> {
            repaint();
        });
        android.addItemListener((ie) -> {
            repaint();
        });
        linux.addItemListener((ie) -> {
            repaint();
        });
        macOS.addItemListener((ie) -> {
            repaint();
        });
        iOS.addItemListener((ie) -> {
            repaint();
        });
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

//    public void itemStateChanged(ItemEvent ie) {
//        repaint();
//    }

    public void paint(Graphics g) {
        msg = "Current State: ";
        g.drawString(msg, 20, 30);
        msg = " Windows: " + windows.getState();
        g.drawString(msg, 20, 140);
        msg = " Android: " + android.getState();
        g.drawString(msg, 20, 160);
        msg = " Linux: " + linux.getState();
        g.drawString(msg, 20, 180);
        msg = " MacOS: " + macOS.getState();
        g.drawString(msg, 20, 200);
        msg = " iOS: " + iOS.getState();
        g.drawString(msg, 20, 220);
    }

    public static void main(String[] args) {
        CheckboxDemo appwin = new CheckboxDemo();
        appwin.setSize(new Dimension(240, 240));
        appwin.setTitle("Checkbox Demo");
        appwin.setVisible(true);
    }
}