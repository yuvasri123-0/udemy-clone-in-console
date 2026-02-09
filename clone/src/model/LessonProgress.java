package model;

public class LessonProgress {
    private int userId;
    private int lessonId;

    public LessonProgress(int userId, int lessonId) {
        this.userId = userId;
        this.lessonId = lessonId;
    }

    public int getUserId() { return userId; }
    public int getLessonId() { return lessonId; }
}
