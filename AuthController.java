package controller;

import java.sql.*;
import model.DBConnection;

public class AuthController {

    public static String login(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT role FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("role");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}