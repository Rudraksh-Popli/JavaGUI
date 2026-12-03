package AWT.layouts;

import java.awt.*;
import java.awt.event.*;

public class InsetsDemo extends Frame {
    public InsetsDemo() {
        setBackground(Color.cyan);
        add(new Button("This is across the top."), BorderLayout.NORTH);
        add(new Button("The footer message might go here."), BorderLayout.SOUTH);
        add(new Button("Right"), BorderLayout.EAST);
        add(new Button("Left"), BorderLayout.WEST);
        String msg = "The reasonable man adapts " +
                "himself to the world;\n" +
                "the unreasonable one persists in " +
                "trying to adapt the world to himself.\n" +
                "Therefore all progress depends " +
                "on the unreasonable man.\n\n" +
                "        - George Bernard Shaw\n\n";
        add(new TextArea(msg), BorderLayout.CENTER);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public Insets getInsets() {
        return new Insets(40, 20, 10, 20);
    }

    public static void main(String[] args) {
        InsetsDemo appwin = new InsetsDemo();
        appwin.setSize(new Dimension(300, 200));
        appwin.setTitle("Insets Demo");
        appwin.setVisible(true);
    }
}