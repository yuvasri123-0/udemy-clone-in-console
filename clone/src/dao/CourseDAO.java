package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Course;
import util.DBConnection;

public class CourseDAO {

    // ================= ADD COURSE (Instructor) =================
    public boolean addCourse(Course course) {

        String sql =
            "INSERT INTO courses (title, description, price, category, instructor_id) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setDouble(3, course.getPrice());
            ps.setString(4, course.getCategory());
            ps.setInt(5, course.getInstructorId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= VIEW ALL COURSES (Student) =================
    public List<Course> getAllCourses() {

        List<Course> courses = new ArrayList<>();

        String sql =
            "SELECT course_id, title, price, category FROM courses";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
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

    // ================= GET COURSE TITLE BY ID (Certificate) =================
    public String getCourseTitleById(int courseId) {

        String sql = "SELECT title FROM courses WHERE course_id = ?";
        String title = "";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                title = rs.getString("title");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return title;
    }
}
