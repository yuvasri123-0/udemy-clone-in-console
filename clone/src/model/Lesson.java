package model;

public class Lesson {

    private int lessonId;
    private int courseId;
    private String title;
    private String content;

    // Empty constructor
    public Lesson() {}

    // Constructor for add lesson
    public Lesson(int courseId, String title, String content) {
        this.courseId = courseId;
        this.title = title;
        this.content = content;
    }

    // Getters & Setters
    public int getLessonId() {
        return lessonId;
    }

    public void setLessonId(int lessonId) {
        this.lessonId = lessonId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
