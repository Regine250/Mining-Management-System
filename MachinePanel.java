package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import model.DBConnection;

public class MachinePanel extends JPanel {

    DefaultTableModel model;
    JTable table;

    public MachinePanel() {
        setLayout(new BorderLayout());

        // Table
        model = new DefaultTableModel(new String[]{"ID","Name","Location","Status"},0);
        table = new JTable(model);
        loadData();

        // Form
        JPanel form = new JPanel();
        JTextField name = new JTextField(10);
        JTextField location = new JTextField(10);

        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton update = new JButton("Update");

        form.add(name);
        form.add(location);
        form.add(add);
        form.add(update);
        form.add(delete);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);

        // ADD
        add.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO machines(name,location,status) VALUES(?,?,?)"
                );
                ps.setString(1, name.getText());
                ps.setString(2, location.getText());
                ps.setString(3, "Active");
                ps.executeUpdate();
                loadData();
            } catch(Exception ex){ex.printStackTrace();}
        });

        // DELETE
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            int id = (int) model.getValueAt(row,0);

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM machines WHERE id=?"
                );
                ps.setInt(1, id);
                ps.executeUpdate();
                loadData();
            } catch(Exception ex){ex.printStackTrace();}
        });

        // UPDATE
        update.addActionListener(e -> {
            int row = table.getSelectedRow();
            int id = (int) model.getValueAt(row,0);

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE machines SET name=?, location=? WHERE id=?"
                );
                ps.setString(1, name.getText());
                ps.setString(2, location.getText());
                ps.setInt(3, id);
                ps.executeUpdate();
                loadData();
            } catch(Exception ex){ex.printStackTrace();}
        });
    }

    void loadData() {
        try {
            model.setRowCount(0);
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM machines");

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getString("status")
                });
            }
        } catch(Exception e){e.printStackTrace();}
    }
}