package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Enrollment;
import model.Course;
import util.DBConnection;

public class EnrollmentDAO {

    // ================= ENROLL COURSE =================
    public boolean enrollCourse(Enrollment enrollment) {

        String checkSql =
            "SELECT enrollment_id FROM enrollments WHERE user_id = ? AND course_id = ?";

        String insertSql =
            "INSERT INTO enrollments (user_id, course_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // check already enrolled
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, enrollment.getUserId());
            checkPs.setInt(2, enrollment.getCourseId());
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                System.out.println("❌ Already enrolled in this course");
                return false;
            }

            // enroll
            PreparedStatement insertPs = con.prepareStatement(insertSql);
            insertPs.setInt(1, enrollment.getUserId());
            insertPs.setInt(2, enrollment.getCourseId());

            return insertPs.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= MY COURSES =================
    public List<Course> getMyCourses(int userId) {

        List<Course> courses = new ArrayList<>();

        String sql =
            "SELECT c.course_id, c.title, c.price, c.category " +
            "FROM courses c " +
            "JOIN enrollments e ON c.course_id = e.course_id " +
            "WHERE e.user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setTitle(rs.getString("title"));
                course.setPrice(rs.getDouble("price"));
                course.setCategory(rs.getString("category"));

                courses.add(course);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return courses;
    }
}
