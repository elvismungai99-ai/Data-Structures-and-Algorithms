import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class User {
    protected String userId;
    protected String name;

    public User (String id, String userName) {
        this.userId = id;
        this.name = userName;
    }
    public void login() {
        System.out.println(name + " has logged in");
    }
    public abstract void showPermissions();
}

class Student extends User {
    private List<String> enrolledCourse;
    public Student (String id, String userName) {
        super(id, userName);

        this.enrolledCourse = new ArrayList<>();
    }
    @Override
    public void showPermissions() {
        System.out.println("permission: view content");
    }

    public void enroll (String courseName){
        enrolledCourse.add(courseName);
        System.out.println(name + " enrolled in " + courseName);
    }

    public List<String> getEnrolledCourse() {
        return enrolledCourse;
    }
}

class Instructor extends User {
    public Instructor(String id, String userName){
        super(id, userName);
    }

    @Override
    public void showPermissions() {
        System.out.println("permissions: create content");
    }
    public void uploadLessons(String course, String title) {
        System.out.println(name + " uploaded \"" + title + "\" to " + course);
    }
}



public class ElearningSystem {
    private static String getInput (Scanner scanner, String prompt) {
        System.out.print(prompt + " ");
        return scanner.nextLine().trim();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("E-learning");

        String studentId = getInput(scanner,"enter Student Id");
        String studentName = getInput(scanner,"enter Student Name");
        String instructorName = getInput(scanner,"enter Instructor Name");
        String instructorId = getInput(scanner,"enter instructor Id");
        String activeCourse = getInput(scanner,"enter Course Name");
        String lessonName = getInput(scanner,"enter Lesson Title");

        System.out.println("E-learning System Running");

        Student user1 = new Student(studentId, studentName);
        Instructor user2 = new Instructor(instructorId, instructorName);

        user1.login();
        user1.showPermissions();
        System.out.println();

        user2.login();
        user2.showPermissions();
        System.out.println();

        user1.enroll(activeCourse);
        user2.uploadLessons(activeCourse, lessonName);
        scanner.close();
    }
}
