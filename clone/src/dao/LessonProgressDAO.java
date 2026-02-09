package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class LessonProgressDAO {

    // ================= MARK LESSON COMPLETED =================
    public boolean markCompleted(int userId, int lessonId) {

        String sql =
            "INSERT INTO lesson_progress (user_id, lesson_id, completed, completed_at) " +
            "VALUES (?, ?, TRUE, NOW()) " +
            "ON DUPLICATE KEY UPDATE completed = TRUE, completed_at = NOW()";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, lessonId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= GET COMPLETED LESSON COUNT =================
    // (Optional – useful for debugging / interview explanation)
    public int getCompletedLessons(int userId, int courseId) {

        String sql =
            "SELECT COUNT(*) " +
            "FROM lesson_progress lp " +
            "JOIN lessons l ON lp.lesson_id = l.lesson_id " +
            "WHERE lp.user_id = ? AND l.course_id = ? AND lp.completed = TRUE";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ================= CALCULATE PROGRESS % =================
    public double getProgressPercentage(int userId, int courseId) {

        String sql =
            "SELECT " +
            "IFNULL( " +
            " (SELECT COUNT(*) FROM lesson_progress lp " +
            "  JOIN lessons l ON lp.lesson_id = l.lesson_id " +
            "  WHERE lp.user_id = ? AND l.course_id = ? AND lp.completed = TRUE) * 100.0 / " +
            " NULLIF((SELECT COUNT(*) FROM lessons WHERE course_id = ?), 0), " +
            " 0 ) AS progress";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, courseId);
            ps.setInt(3, courseId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("progress");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0.0;
    }
}
