package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;

public class CertificateDAO {

    public boolean issueCertificate(int userId, int courseId) {

        String sql =
            "INSERT INTO certificates (user_id, course_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, courseId);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            // Already issued (unique constraint)
            return false;
        }
    }
}
