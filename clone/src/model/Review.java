package model;

public class Review {

    private int userId;
    private int courseId;
    private int rating;
    private String comment;

    public Review(int userId, int courseId, int rating, String comment) {
        this.userId = userId;
        this.courseId = courseId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getUserId() { return userId; }
    public int getCourseId() { return courseId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}
