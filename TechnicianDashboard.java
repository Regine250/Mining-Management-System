package view;

import javax.swing.*;

public class TechnicianDashboard {
    public TechnicianDashboard() {
        JFrame frame = new JFrame("Technician");

        JTextArea area = new JTextArea(10,30);
        frame.add(new JScrollPane(area));

        area.setText("View and update tasks here");

        frame.setSize(400,300);
        frame.setVisible(true);
    }
}