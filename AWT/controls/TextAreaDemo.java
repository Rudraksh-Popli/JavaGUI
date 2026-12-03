package AWT.controls;

import java.awt.*;
import java.awt.event.*;

public class TextAreaDemo extends Frame {
    public TextAreaDemo() {
        setLayout(new FlowLayout());
        String val = "kjdklasjdoiasjdiowajdnasoidnasondosjaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsnvhgfghhgfgfgdffdsfddfgtfdrgtfaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoijdasoidjosaidjsaod\n" +
                "iojasdoijapoid\n";
        TextArea ta = new TextArea(val, 10, 30);
        add(ta);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        TextAreaDemo appwin = new TextAreaDemo();
        appwin.setSize(new Dimension(300, 220));
        appwin.setTitle("TextArea Demo");
        appwin.setVisible(true);
    }
}