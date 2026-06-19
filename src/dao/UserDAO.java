package dao;

import java.sql.*;

public class UserDAO {

    Connection con;

    // =========================
    // Constructor - DB Connection
    // =========================
    public UserDAO() {
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_db",
                    "root",
                    "Deekshi@123"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // LOGIN METHOD
    // =========================
    public String login(String username, String password) {

        try {

            String sql = "SELECT role FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("role"); // ADMIN or USER
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
