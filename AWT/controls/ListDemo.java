package AWT.controls;

import java.awt.*;
import java.awt.event.*;

public class ListDemo extends Frame implements ItemListener {
    String msg = "";
    List os;
    List browser;

    public ListDemo() {
        setLayout(new FlowLayout());
        os = new List(4, true);
        browser = new List(4);
        os.add("Windows");
        os.add("Android");
        os.add("Linux");
        os.add("MacOS");
        os.add("iOS");
        browser.add("Edge");
        browser.add("Chrome");
        browser.add("Firefox");
        browser.add("Brave");
        browser.add("Safari");
        os.select(0);
        browser.select(3);
        add(os);
        add(browser);
        os.addItemListener(this);
        browser.addItemListener(this);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void itemStateChanged(ItemEvent ae) {
        repaint();
    }

    public void paint(Graphics g) {
        String[] names;
//        int[] idx;
        msg = "Current OS: ";
        names = os.getSelectedItems();
//        idx = os.getSelectedIndexes();
        for (String str : names) {
            msg += str + " ";
        }
//        for (int i : idx) {
//            msg += os.getItem(i) + " ";
//        }
        g.drawString(msg, 20, 120);
        msg = "Current Browser: ";
        msg += browser.getSelectedItem();
        g.drawString(msg, 20, 140);
    }

    public static void main(String[] args) {
        ListDemo appwin = new ListDemo();
        appwin.setSize(new Dimension(300, 180));
        appwin.setTitle("List Demo");
        appwin.setVisible(true);
    }
}