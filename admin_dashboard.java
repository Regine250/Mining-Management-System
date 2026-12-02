package view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard {

    public AdminDashboard() {
        JFrame frame = new JFrame("Mining Maintenance System - Admin");

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(5,1));
        sidebar.setBackground(new Color(30,30,30));

        JButton machinesBtn = new JButton("Machines");
        JButton tasksBtn = new JButton("Tasks");
        JButton reportsBtn = new JButton("Reports");

        sidebar.add(machinesBtn);
        sidebar.add(tasksBtn);
        sidebar.add(reportsBtn);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new CardLayout());

        mainPanel.add(new MachinePanel(), "machines");

        // Layout
        frame.setLayout(new BorderLayout());
        frame.add(sidebar, BorderLayout.WEST);
        frame.add(mainPanel, BorderLayout.CENTER);

        machinesBtn.addActionListener(e -> {
            ((CardLayout) mainPanel.getLayout()).show(mainPanel, "machines");
        });

        frame.setSize(800,500);
        frame.setVisible(true);
    }
}