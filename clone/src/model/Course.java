package model;

public class Course {

    private int courseId;
    private String title;
    private String description;
    private double price;
    private String category;
    private int instructorId;

    // Empty constructor (IMPORTANT for DB fetch)
    public Course() {}

    // Constructor for Instructor add course
    public Course(String title, String description, double price,
                  String category, int instructorId) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.category = category;
        this.instructorId = instructorId;
    }

    // ================= GETTERS =================
    public int getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getInstructorId() {
        return instructorId;
    }

    // ================= SETTERS (🔥 REQUIRED) =================
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }
}
