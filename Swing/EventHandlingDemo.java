package Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EventHandlingDemo {
    JLabel jlab;

    public EventHandlingDemo() {
        JFrame jfrm = new JFrame("Event Handling Demo");
        jfrm.setLayout(new FlowLayout());
        jfrm.setSize(220, 90);
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JButton jbtnAlpha = new JButton("Alpha");
        JButton jbtnBeta = new JButton("Beta");
        jbtnAlpha.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jlab.setText("Alpha was pressed.");
            }
        });
        jbtnBeta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jlab.setText("Beta was pressed.");
            }
        });
        jfrm.add(jbtnAlpha);
        jfrm.add(jbtnBeta);
        jlab = new JLabel("Press a Button.");
        jfrm.add(jlab);
        jfrm.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new EventHandlingDemo();
            }
        });
    }
}