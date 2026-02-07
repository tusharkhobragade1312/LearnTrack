package com.airtribe.learntrack;

import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        boolean running = true;

        System.out.println("=====================================");
        System.out.println("   Welcome to LearnTrack System");
        System.out.println(" Student & Course Management (Core Java)");
        System.out.println("=====================================");

        while (running) {
            try {
                showMainMenu();
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        handleStudentMenu(studentService);
                        break;

                    case MenuOptions.COURSE_MANAGEMENT:
                        handleCourseMenu(courseService);
                        break;

                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        handleEnrollmentMenu(enrollmentService);
                        break;

                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println("Thank you for using LearnTrack. Goodbye!");
                        break;

                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.INVALID_INPUT);
            } catch (EntityNotFoundException | InvalidInputException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /* ================= STUDENT MENU ================= */

    private static void handleStudentMenu(StudentService studentService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n----- Student Management -----");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Deactivate Student");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        System.out.print("First Name: ");
                        String fn = scanner.nextLine();
                        System.out.print("Last Name: ");
                        String ln = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Batch: ");
                        String batch = scanner.nextLine();

                        Student student = studentService.addStudent(fn, ln, email, batch);
                        System.out.println("Student added with ID: " + student.getId());
                        break;

                    case MenuOptions.VIEW_STUDENTS:
                        List<Student> students = studentService.getAllStudents();
                        for (Student s : students) {
                            System.out.println(
                                    s.getId() + " | " +
                                            s.getDisplayName() + " | " +
                                            s.getBatch() + " | " +
                                            (s.isActive() ? "ACTIVE" : "INACTIVE"));
                        }
                        break;

                    case MenuOptions.SEARCH_STUDENT:
                        System.out.print("Enter Student ID: ");
                        int sid = Integer.parseInt(scanner.nextLine());
                        Student s = studentService.getStudentById(sid);
                        System.out.println(
                                s.getId() + " | " +
                                        s.getDisplayName() + " | " +
                                        s.getBatch() + " | " +
                                        (s.isActive() ? "ACTIVE" : "INACTIVE"));
                        break;

                    case MenuOptions.DEACTIVATE_STUDENT:
                        System.out.print("Enter Student ID: ");
                        int did = Integer.parseInt(scanner.nextLine());
                        studentService.deactivateStudent(did);
                        System.out.println("Student deactivated successfully.");
                        break;

                    case MenuOptions.EXIT:
                        back = true;
                        break;

                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.INVALID_INPUT);
            }
        }
    }

    /* ================= COURSE MENU ================= */

    private static void handleCourseMenu(CourseService courseService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n----- Course Management -----");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate/Deactivate Course");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        System.out.print("Course Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Duration (weeks): ");
                        int duration = Integer.parseInt(scanner.nextLine());

                        Course course = courseService.addCourse(name, desc, duration);
                        System.out.println("Course added with ID: " + course.getId());
                        break;

                    case MenuOptions.VIEW_COURSES:
                        for (Course c : courseService.getAllCourses()) {
                            System.out.println(
                                    c.getId() + " | " +
                                            c.getCourseName() + " | " +
                                            c.getDurationInWeeks() + " weeks | " +
                                            (c.isActive() ? "ACTIVE" : "INACTIVE"));
                        }
                        break;

                    case MenuOptions.TOGGLE_COURSE_STATUS:
                        System.out.print("Enter Course ID: ");
                        int cid = Integer.parseInt(scanner.nextLine());
                        courseService.toggleCourseStatus(cid);
                        System.out.println("Course status updated.");
                        break;

                    case MenuOptions.EXIT:
                        back = true;
                        break;

                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.INVALID_INPUT);
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    /* ================= ENROLLMENT MENU ================= */

    private static void handleEnrollmentMenu(EnrollmentService enrollmentService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n----- Enrollment Management -----");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Enrollments by Student");
            System.out.println("3. Update Enrollment Status");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(scanner.nextLine());
                        System.out.print("Course ID: ");
                        int cid = Integer.parseInt(scanner.nextLine());

                        Enrollment enrollment = enrollmentService.enrollStudent(sid, cid);
                        System.out.println(
                                "Enrollment successful. ID: " + enrollment.getId());
                        break;

                    case MenuOptions.VIEW_ENROLLMENTS:
                        System.out.print("Student ID: ");
                        int vsid = Integer.parseInt(scanner.nextLine());
                        for (Enrollment e : enrollmentService.getEnrollmentsByStudent(vsid)) {
                            System.out.println(
                                    e.getId() + " | Course ID: " +
                                            e.getCourseId() + " | Status: " +
                                            e.getStatus());
                        }
                        break;

                    case MenuOptions.UPDATE_ENROLLMENT_STATUS:
                        System.out.print("Enrollment ID: ");
                        int eid = Integer.parseInt(scanner.nextLine());

                        System.out.println("1. COMPLETED");
                        System.out.println("2. CANCELLED");
                        int st = Integer.parseInt(scanner.nextLine());

                        EnrollmentStatus status = (st == 1)
                                ? EnrollmentStatus.COMPLETED
                                : EnrollmentStatus.CANCELLED;

                        enrollmentService.updateEnrollmentStatus(eid, status);
                        System.out.println("Enrollment status updated.");
                        break;

                    case MenuOptions.EXIT:
                        back = true;
                        break;

                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.INVALID_INPUT);
            }
        }
    }
}
