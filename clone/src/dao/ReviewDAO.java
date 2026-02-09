package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;
import model.Review;

public class ReviewDAO {

    public boolean addReview(Review review) {

        String sql =
            "INSERT INTO reviews (user_id, course_id, rating, review_text) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, review.getUserId());
            ps.setInt(2, review.getCourseId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getComment());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ You already reviewed this course");
            return false;
        }
    }
}
