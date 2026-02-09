package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;
import util.PasswordUtil;

public class UserDAO {

    // ================= REGISTER USER =================
    public boolean registerUser(User user) {

        String checkEmailSql = "SELECT user_id FROM users WHERE email = ?";
        String insertSql =
                "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // 1. Check if email already exists
            PreparedStatement checkStmt = con.prepareStatement(checkEmailSql);
            checkStmt.setString(1, user.getEmail());
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("❌ Email already registered");
                return false;
            }

            // 2. Hash password
            String hashedPassword = PasswordUtil.hashPassword(user.getPassword());

            // 3. Insert new user
            PreparedStatement insertStmt = con.prepareStatement(insertSql);
            insertStmt.setString(1, user.getName());
            insertStmt.setString(2, user.getEmail());
            insertStmt.setString(3, hashedPassword);
            insertStmt.setString(4, user.getRole());

            int rows = insertStmt.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= LOGIN USER =================
    public User loginUser(String email, String password) {

        String sql =
                "SELECT user_id, name, email, password, role, status " +
                "FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Email not found");
                return null;
            }

            String storedHash = rs.getString("password");
            String inputHash = PasswordUtil.hashPassword(password);

            if (!storedHash.equals(inputHash)) {
                System.out.println("❌ Invalid password");
                return null;
            }

            if (!"ACTIVE".equals(rs.getString("status"))) {
                System.out.println("❌ Account blocked");
                return null;
            }

            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setRole(rs.getString("role"));
            user.setStatus(rs.getString("status"));

            return user;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
