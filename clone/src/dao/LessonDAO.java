package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Lesson;
import util.DBConnection;

public class LessonDAO {

    // ================= ADD LESSON =================
    public boolean addLesson(Lesson lesson) {

        String sql =
            "INSERT INTO lessons (course_id, title, content) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, lesson.getCourseId());
            ps.setString(2, lesson.getTitle());
            ps.setString(3, lesson.getContent());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= GET LESSONS BY COURSE =================
    public List<Lesson> getLessonsByCourse(int courseId) {

        List<Lesson> lessons = new ArrayList<>();

        String sql =
            "SELECT lesson_id, title, content FROM lessons WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Lesson lesson = new Lesson();
                lesson.setLessonId(rs.getInt("lesson_id"));
                lesson.setTitle(rs.getString("title"));
                lesson.setContent(rs.getString("content"));

                lessons.add(lesson);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lessons;
    }

    // ================= GET COURSE ID BY LESSON ID (🔥 NEW FIX) =================
    public int getCourseIdByLessonId(int lessonId) {

        String sql = "SELECT course_id FROM lessons WHERE lesson_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, lessonId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("course_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // invalid lesson
    }
}
