package AWT.controls;

import java.awt.*;
import java.awt.event.*;

public class ScrollbarDemo extends Frame implements AdjustmentListener {
    String msg = "";
    Scrollbar vertSB;
    Scrollbar horzSB;

    public ScrollbarDemo() {
        setLayout(new FlowLayout());
        vertSB = new Scrollbar(Scrollbar.VERTICAL, 0, 1, 0, 200);
        vertSB.setPreferredSize(new Dimension(20, 100));
        horzSB = new Scrollbar(Scrollbar.HORIZONTAL, 0, 1, 0, 100);
        horzSB.setPreferredSize(new Dimension(100, 20));
        add(vertSB);
        add(horzSB);
        vertSB.addAdjustmentListener(this);
        horzSB.addAdjustmentListener(this);
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                int x = me.getX();
                int y = me.getY();
                vertSB.setValue(y);
                horzSB.setValue(x);
                repaint();
            }
        });
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void adjustmentValueChanged(AdjustmentEvent ae) {
        repaint();
    }

    public void paint(Graphics g) {
        msg = "Vertical " + vertSB.getValue();
        msg += ", Horizontal " + horzSB.getValue();
        g.drawString(msg, 20, 160);
        g.drawString("*", horzSB.getValue(), vertSB.getValue());
    }

    public static void main(String[] args) {
        ScrollbarDemo appwin = new ScrollbarDemo();
        appwin.setSize(new Dimension(300, 180));
        appwin.setTitle("Scrollbar Demon");
        appwin.setVisible(true);
    }
}