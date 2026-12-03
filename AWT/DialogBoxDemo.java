package AWT;

import java.awt.*;
import java.awt.event.*;

public class DialogBoxDemo extends Frame {
    String msg = "";
    CheckboxMenuItem debug;
    CheckboxMenuItem test;
    SampleDialog myDialog;

    public DialogBoxDemo() {
        myDialog = new SampleDialog(this, "New Dialog Box");
        MenuBar mBar = new MenuBar();
        setMenuBar(mBar);

        Menu file = new Menu("File");
        MenuItem item1;
        MenuItem item2;
        MenuItem item3;
        MenuItem item4;
        MenuItem item5;
        file.add(item1 = new MenuItem("New..."));
        file.add(item2 = new MenuItem("Open..."));
        file.add(item3 = new MenuItem("Close"));
        file.add(item4 = new MenuItem("-"));
        file.add(item5 = new MenuItem("Quit"));
        mBar.add(file);

        Menu edit = new Menu("Edit");
        MenuItem item6;
        MenuItem item7;
        MenuItem item8;
        MenuItem item9;
        edit.add(item6 = new MenuItem("Cut"));
        edit.add(item7 = new MenuItem("Copy"));
        edit.add(item8 = new MenuItem("Paste"));
        edit.add(item9 = new MenuItem("-"));

        Menu sub = new Menu("Special");
        MenuItem item10;
        MenuItem item11;
        MenuItem item12;
        sub.add(item10 = new MenuItem("First"));
        sub.add(item11 = new MenuItem("Second"));
        sub.add(item12 = new MenuItem("Third"));
        edit.add(sub);

        debug = new CheckboxMenuItem("Debug");
        edit.add(debug);
        test = new CheckboxMenuItem("Test");
        edit.add(test);

        mBar.add(edit);

        MyMenuHandler handler = new MyMenuHandler();

        item1.addActionListener(handler);
        item2.addActionListener(handler);
        item3.addActionListener(handler);
        item4.addActionListener(handler);
        item6.addActionListener(handler);
        item7.addActionListener(handler);
        item8.addActionListener(handler);
        item9.addActionListener(handler);
        item10.addActionListener(handler);
        item11.addActionListener(handler);
        item12.addActionListener(handler);
        test.addItemListener(handler);
        debug.addItemListener(handler);

        item5.addActionListener((ae) -> {
            System.exit(0);
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    class MyMenuHandler implements ActionListener, ItemListener {
        public void actionPerformed(ActionEvent ae) {
            msg = "You selected ";
            String arg = ae.getActionCommand();
            if (arg.equals("File")) {
                msg += "File.";
            } else if (arg.equals("New...")) {
                msg += "New.";
                myDialog.setVisible(true);
            } else if (arg.equals("Open...")) {
                msg += "Open.";
            } else if (arg.equals("Close")) {
                msg += "Close.";
            } else if (arg.equals("Edit")) {
                msg += "Edit.";
            } else if (arg.equals("Cut")) {
                msg += "Cut.";
            } else if (arg.equals("Copy")) {
                msg += "Copy.";
            } else if (arg.equals("Paste")) {
                msg += "Paste.";
            } else if (arg.equals("Special")) {
                msg += "Special.";
            } else if (arg.equals("First")) {
                msg += "First.";
            } else if (arg.equals("Second")) {
                msg += "Second.";
            } else if (arg.equals("Third")) {
                msg += "Third.";
            } else if (arg.equals("Debug")) {
                msg += "Debug.";
            } else if (arg.equals("Test")) {
                msg += "Test.";
            }
            repaint();
        }

        public void itemStateChanged(ItemEvent ie) {
            repaint();
        }
    }

    class SampleDialog extends Dialog {
        SampleDialog(Frame parent, String title) {
            super(parent, title, false);
            setLayout(new FlowLayout());
            setSize(300, 200);
            add(new Label("Press this button:"));
            Button b;
            add(b = new Button("Cancel"));
            b.addActionListener((ae) -> {
                dispose();
            });
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    dispose();
                }
            });
        }

        public void paint(Graphics g) {
            g.drawString("This is in the dialog box", 20, 80);
        }
    }

    public void paint(Graphics g) {
        g.drawString(msg, 10, 220);
        if (debug.getState()) {
            g.drawString("Debugging is on.", 10, 240);
        } else {
            g.drawString("Debugging is off.", 10, 240);
        }

        if (test.getState()) {
            g.drawString("Testing is on.", 10, 260);
        } else {
            g.drawString("Testing is off.", 10, 260);
        }
    }

    public static void main(String[] args) {
        DialogBoxDemo appwin = new DialogBoxDemo();
        appwin.setSize(new Dimension(250, 300));
        appwin.setTitle("Menu Demo");
        appwin.setVisible(true);
    }
}