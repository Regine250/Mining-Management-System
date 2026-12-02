package view;

import javax.swing.*;

public class ManagerDashboard {
    public ManagerDashboard() {
        JFrame frame = new JFrame("Manager");

        JTextArea area = new JTextArea(10,30);
        frame.add(new JScrollPane(area));

        area.setText("View reports here");

        frame.setSize(400,300);
        frame.setVisible(true);
    }
}