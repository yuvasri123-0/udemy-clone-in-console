package app;

import java.util.Scanner;
import java.util.List;

import dao.UserDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.LessonDAO;
import dao.LessonProgressDAO;
import dao.ReviewDAO;
import dao.CertificateDAO;

import model.User;
import model.Course;
import model.Enrollment;
import model.Lesson;
import model.Review;

public class App {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        while (true) {

            System.out.println("\n===== UDEMY CLONE =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("\n=== USER REGISTER ===");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                System.out.print("Role (STUDENT / INSTRUCTOR): ");
                String role = sc.nextLine().toUpperCase();

                User user = new User(name, email, password, role);
                boolean success = userDAO.registerUser(user);

                System.out.println(success
                        ? "✅ Registration successful"
                        : "❌ Registration failed");

            } else if (choice == 2) {

                System.out.println("\n=== LOGIN ===");

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                User user = userDAO.loginUser(email, password);

                if (user != null) {

                    System.out.println("\n✅ Login successful");
                    System.out.println("Welcome " + user.getName());
                    System.out.println("Role: " + user.getRole());

                    switch (user.getRole()) {
                        case "STUDENT":
                            showStudentMenu(user);
                            break;
                        case "INSTRUCTOR":
                            showInstructorMenu(user);
                            break;
                        case "ADMIN":
                            showAdminMenu();
                            break;
                    }

                } else {
                    System.out.println("❌ Login failed");
                }

            } else if (choice == 3) {
                System.out.println("👋 Thank you! Exiting...");
                break;
            }
        }
    }

    // ================= STUDENT MENU =================
    public static void showStudentMenu(User student) {

        CourseDAO courseDAO = new CourseDAO();
        EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
        LessonDAO lessonDAO = new LessonDAO();
        LessonProgressDAO progressDAO = new LessonProgressDAO();
        ReviewDAO reviewDAO = new ReviewDAO();
        CertificateDAO certDAO = new CertificateDAO();

        while (true) {

            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Courses");
            System.out.println("2. Enroll Course");
            System.out.println("3. My Courses");
            System.out.println("4. View Lessons");
            System.out.println("5. Complete Lesson");
            System.out.println("6. Logout");
            System.out.println("7. Add Review ⭐");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    List<Course> courses = courseDAO.getAllCourses();
                    System.out.println("\nID | Title | Price | Category");
                    System.out.println("--------------------------------");
                    for (Course c : courses) {
                        System.out.println(
                                c.getCourseId() + " | " +
                                c.getTitle() + " | " +
                                c.getPrice() + " | " +
                                c.getCategory()
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter Course ID to enroll: ");
                    int courseId = sc.nextInt();
                    sc.nextLine();

                    Enrollment enrollment =
                            new Enrollment(student.getUserId(), courseId);

                    boolean enrolled =
                            enrollmentDAO.enrollCourse(enrollment);

                    System.out.println(enrolled
                            ? "✅ Enrolled successfully"
                            : "❌ Enrollment failed");
                    break;

                case 3:
                    List<Course> myCourses =
                            enrollmentDAO.getMyCourses(student.getUserId());

                    System.out.println("\nMY COURSES");
                    System.out.println("ID | Title | Price | Category");
                    System.out.println("--------------------------------");

                    for (Course c : myCourses) {
                        System.out.println(
                                c.getCourseId() + " | " +
                                c.getTitle() + " | " +
                                c.getPrice() + " | " +
                                c.getCategory()
                        );
                    }
                    break;

                case 4:
                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    List<Lesson> lessons =
                            lessonDAO.getLessonsByCourse(cid);

                    System.out.println("\nLESSONS");
                    System.out.println("ID | Title");

                    for (Lesson l : lessons) {
                        System.out.println(
                                l.getLessonId() + " | " + l.getTitle()
                        );
                    }
                    break;

                // ✅ FIXED CASE 5 (AUTO COURSE ID)
                case 5:
                    System.out.print("Enter Lesson ID to complete: ");
                    int lessonId = sc.nextInt();
                    sc.nextLine();

                    int progCourseId =
                            lessonDAO.getCourseIdByLessonId(lessonId);

                    if (progCourseId == -1) {
                        System.out.println("❌ Invalid Lesson ID");
                        break;
                    }

                    boolean done =
                            progressDAO.markCompleted(
                                    student.getUserId(), lessonId);

                    if (done) {

                        double progress =
                                progressDAO.getProgressPercentage(
                                        student.getUserId(), progCourseId);

                        System.out.println("✅ Lesson completed");
                        System.out.println("📊 Progress: " +
                                String.format("%.2f", progress) + "%");

                        if (progress >= 99.99) {

                            boolean issued =
                                    certDAO.issueCertificate(
                                            student.getUserId(), progCourseId);

                            String courseTitle =
                                    courseDAO.getCourseTitleById(progCourseId);

                            if (issued) {
                                System.out.println("\n🎓 CERTIFICATE GENERATED 🎓");
                                System.out.println("--------------------------------");
                                System.out.println("Student : " + student.getName());
                                System.out.println("Course  : " + courseTitle);
                                System.out.println("Status  : COMPLETED");
                            } else {
                                System.out.println("ℹ Certificate already issued");
                            }
                        }
                    }
                    break;

                case 7:
                    System.out.print("Enter Course ID: ");
                    int rcourseId = sc.nextInt();
                    sc.nextLine();

                    double prog =
                        progressDAO.getProgressPercentage(
                            student.getUserId(), rcourseId);

                    if (prog < 100) {
                        System.out.println("❌ Complete course to add review");
                        break;
                    }

                    System.out.print("Rating (1–5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Comment: ");
                    String comment = sc.nextLine();

                    Review review =
                        new Review(student.getUserId(), rcourseId, rating, comment);

                    boolean ok = reviewDAO.addReview(review);

                    System.out.println(ok
                        ? "⭐ Review added successfully"
                        : "❌ Review failed");
                    break;

                case 6:
                    System.out.println("👋 Student logged out");
                    return;

                default:
                    System.out.println("❌ Invalid option");
            }
        }
    }

    // ================= INSTRUCTOR MENU =================
    public static void showInstructorMenu(User instructor) {

        CourseDAO courseDAO = new CourseDAO();
        LessonDAO lessonDAO = new LessonDAO();

        while (true) {

            System.out.println("\n--- INSTRUCTOR MENU ---");
            System.out.println("1. Add Course");
            System.out.println("2. Add Lesson");
            System.out.println("3. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    Course course = new Course(
                            title, description, price, category,
                            instructor.getUserId());

                    courseDAO.addCourse(course);
                    System.out.println("✅ Course added");
                    break;

                case 2:
                    System.out.print("Course ID: ");
                    int cid2 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Lesson Title: ");
                    String lt = sc.nextLine();

                    System.out.print("Lesson Content: ");
                    String lc = sc.nextLine();

                    lessonDAO.addLesson(new Lesson(cid2, lt, lc));
                    System.out.println("✅ Lesson added");
                    break;

                case 3:
                    System.out.println("👋 Instructor logged out");
                    return;
            }
        }
    }

    // ================= ADMIN MENU =================
    public static void showAdminMenu() {
        System.out.println("Admin features coming soon...");
    }
}
