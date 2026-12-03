package Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class JListDemo {
    String[] cities = {"New York", "Chicago", "Houston",
            "Denver", "Los Angeles", "Seattle",
            "London", "Paris", "New Delhi",
            "Hong Kong", "Tokyo", "Sydney"};

    public JListDemo() {
        JFrame jfrm = new JFrame("JList Demo");
        jfrm.setLayout(new FlowLayout());
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrm.setSize(200, 200);
        JList<String> jlst = new JList<String>(cities);
        jlst.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane jsp = new JScrollPane(jlst);
        jsp.setPreferredSize(new Dimension(120, 90));
        JLabel jlb = new JLabel("Choose a City");
        jlst.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int idx = jlst.getSelectedIndex();
                if (idx != -1) {
                    jlb.setText("Current Selection: " + cities[idx]);
                } else {
                    jlb.setText("Choose a City");
                }
            }
        });
        jfrm.add(jsp);
        jfrm.add(jlb);
        jfrm.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new JListDemo();
            }
        });
    }
}