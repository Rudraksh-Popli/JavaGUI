package AWT.layouts;

import java.awt.*;
import java.awt.event.*;

public class CardLayoutDemo extends Frame {
    Checkbox windows10;
    Checkbox windows7;
    Checkbox windows8;
    Checkbox android;
    Checkbox linux;
    Checkbox macOS;
    Checkbox iOS;
    Panel osCards;
    CardLayout cardLO;
    Button win;
    Button others;

    public CardLayoutDemo() {
        setLayout(new FlowLayout());
        win = new Button("Windows");
        others = new Button("Others");
        add(win);
        add(others);
        cardLO = new CardLayout();
        osCards = new Panel();
        osCards.setLayout(cardLO);
        windows7 = new Checkbox("Windows 7");
        windows8 = new Checkbox("Windows 8");
        windows10 = new Checkbox("Windows 10");
        android = new Checkbox("Android");
        linux = new Checkbox("Linux");
        macOS = new Checkbox("MacOS");
        iOS = new Checkbox("iOS");
        Panel winPan = new Panel();
        winPan.add(windows7);
        winPan.add(windows8);
        winPan.add(windows10);
        Panel othersPan = new Panel();
        othersPan.add(android);
        othersPan.add(linux);
        othersPan.add(macOS);
        othersPan.add(iOS);
        osCards.add(winPan, "Windows");
        osCards.add(othersPan, "Others");
        add(osCards);
        win.addActionListener((ae) -> {
            cardLO.show(osCards, "Windows");
        });
        others.addActionListener((ae) -> {
            cardLO.show(osCards, "Others");
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                cardLO.next(osCards);
            }
        });
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        CardLayoutDemo appwin = new CardLayoutDemo();
        appwin.setSize(new Dimension(300, 220));
        appwin.setTitle("CardLayout Demo");
        appwin.setVisible(true);
    }
}