package Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JCheckBoxDemo implements ItemListener {
    JLabel jlab;

    public JCheckBoxDemo() {
        JFrame jfrm = new JFrame("JCheckBox Demo");
        jfrm.setLayout(new FlowLayout());
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrm.setSize(250, 100);
        JCheckBox jcb = new JCheckBox("C");
        jcb.addItemListener(this);
        jfrm.add(jcb);
        jcb = new JCheckBox("C++");
        jcb.addItemListener(this);
        jfrm.add(jcb);
        jcb = new JCheckBox("Java");
        jcb.addItemListener(this);
        jfrm.add(jcb);
        jcb = new JCheckBox("Perl");
        jcb.addItemListener(this);
        jfrm.add(jcb);
        jlab = new JLabel("Select Languages");
        jfrm.add(jlab);
        jfrm.setVisible(true);
    }

    public void itemStateChanged(ItemEvent ie) {
        JCheckBox jcb = (JCheckBox) ie.getItem();
        if (jcb.isSelected()) {
            jlab.setText(jcb.getText() + " is selected");
        } else {
            jlab.setText(jcb.getText() + " is cleared.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new JCheckBoxDemo();
            }
        });
    }
}