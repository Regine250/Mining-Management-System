package view;

import javax.swing.*;
import controller.AuthController;

public class LoginFrame {
    public LoginFrame() {
        JFrame frame = new JFrame("Login");

        JTextField user = new JTextField(10);
        JPasswordField pass = new JPasswordField(10);
        JButton login = new JButton("Login");

        frame.setLayout(new java.awt.FlowLayout());

        frame.add(new JLabel("Username"));
        frame.add(user);
        frame.add(new JLabel("Password"));
        frame.add(pass);
        frame.add(login);

        login.addActionListener(e -> {
            String role = AuthController.login(
                    user.getText(),
                    new String(pass.getPassword())
            );

            if (role == null) {
                JOptionPane.showMessageDialog(frame, "Invalid Login");
            } else {
                frame.dispose();

                if (role.equals("Admin")) new AdminDashboard();
                if (role.equals("Technician")) new TechnicianDashboard();
                if (role.equals("Manager")) new ManagerDashboard();
            }
        });

        frame.setSize(300,200);
        frame.setVisible(true);
    }
}