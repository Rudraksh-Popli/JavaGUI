package EventHandling;

import java.awt.*;
import java.awt.event.*;

public class AdapterClassDemo extends Frame {
    String msg = "";

    public AdapterClassDemo() {
        addMouseListener(new MyMouseAdapter(this));
        addMouseMotionListener(new MyMouseAdapter(this));
        addWindowListener(new MyWindowAdapter3());
    }

    public void paint(Graphics g) {
        g.drawString(msg, 20, 80);
    }

    public static void main(String[] args) {
        AdapterClassDemo appwin = new AdapterClassDemo();
        appwin.setSize(new Dimension(200, 150));
        appwin.setTitle("Adapter Class Demo");
        appwin.setVisible(true);
    }
}

class MyMouseAdapter extends MouseAdapter {
    AdapterClassDemo adapterClassDemo;

    public MyMouseAdapter(AdapterClassDemo adapterClassDemo) {
        this.adapterClassDemo = adapterClassDemo;
    }

    public void mouseClicked(MouseEvent me) {
        adapterClassDemo.msg = "Mouse Clicked.";
        adapterClassDemo.repaint();
    }

    public void mouseDragged(MouseEvent me) {
        adapterClassDemo.msg = "Mouse Dragged.";
        adapterClassDemo.repaint();
    }
}

class MyWindowAdapter3 extends WindowAdapter {
    public void windowClosing(WindowEvent we) {
        System.exit(0);
    }
}