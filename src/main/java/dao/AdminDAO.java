package dao;

import model.Admin;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    /**
     * Validates admin credentials against database.
     * @param username Provided username
     * @param password Provided password
     * @return Admin object if valid, null otherwise
     */
    public Admin validateAdmin(String username, String password) {
        Admin admin = null;
        String sql = "SELECT id, username, password FROM admins WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    admin = new Admin(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error validating admin credentials: " + e.getMessage());
            e.printStackTrace();
        }

        return admin;
    }
}
