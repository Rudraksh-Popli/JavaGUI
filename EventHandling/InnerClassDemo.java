package EventHandling;

import java.awt.*;
import java.awt.event.*;

public class InnerClassDemo extends Frame {
    String msg = "";

    public InnerClassDemo() {
        addMouseListener(new MyMouseAdapter());
        addMouseMotionListener(new MyMouseAdapter());
        addWindowListener(new MyWindowAdapter4());
    }

    class MyMouseAdapter extends MouseAdapter {
        public void mouseClicked(MouseEvent me) {
            msg = "Mouse Clicked.";
            repaint();
        }

        public void mouseDragged(MouseEvent me) {
            msg = "Mouse Dragged.";
            repaint();
        }
    }

    class MyWindowAdapter4 extends WindowAdapter {
        public void windowClosing(WindowEvent we) {
            System.exit(0);
        }
    }

    public void paint(Graphics g) {
        g.drawString(msg, 20, 80);
    }

    public static void main(String[] args) {
        InnerClassDemo appwin = new InnerClassDemo();
        appwin.setSize(new Dimension(200, 150));
        appwin.setTitle("Inner Class Demo");
        appwin.setVisible(true);
    }
}