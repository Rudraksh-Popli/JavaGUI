package AWT.controls;

import java.awt.*;
import java.awt.event.*;

//public class RadioButtonDemo extends Frame implements ItemListener {
public class RadioButtonDemo extends Frame {
    String msg = "";
    CheckboxGroup cbg;
    Checkbox windows;
    Checkbox android;
    Checkbox linux;
    Checkbox macOS;
    Checkbox iOS;

    public RadioButtonDemo() {
        setLayout(new FlowLayout());
        cbg = new CheckboxGroup();
        windows = new Checkbox("Windows", cbg, true);
        android = new Checkbox("Android", cbg, false);
        linux = new Checkbox("Linux", cbg, false);
        macOS = new Checkbox("MacOS", cbg, false);
        iOS = new Checkbox("iOS", cbg, false);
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
        msg = "Current Selection: ";
        msg += cbg.getSelectedCheckbox().getLabel();
        g.drawString(msg, 20, 120);
    }

    public static void main(String[] args) {
        RadioButtonDemo appwin = new RadioButtonDemo();
        appwin.setSize(new Dimension(240, 240));
        appwin.setTitle("Radio Button Demo");
        appwin.setVisible(true);
    }
}