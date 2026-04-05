package Patrick.com;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * MainAdminUI
 * Console-based UI for admin to manage the Student Records Management System
 */
public class MainAdminUI {

    private final Scanner scanner = new Scanner(System.in);

    private final StudentService studentService;
    private final CourseService courseService;
    private final TutorService tutorService;
    private final EnrollmentService enrollmentService;
    private final ExaminationResultService resultService;
    private final CourseAllocationService allocationService;

    public MainAdminUI(StudentService studentService, CourseService courseService,
                       TutorService tutorService, EnrollmentService enrollmentService,
                       ExaminationResultService resultService, CourseAllocationService allocationService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.tutorService = tutorService;
        this.enrollmentService = enrollmentService;
        this.resultService = resultService;
        this.allocationService = allocationService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Records Management System ===");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Tutor Management");
            System.out.println("4. Enrollment Management");
            System.out.println("5. Examination Results");
            System.out.println("6. Course Allocation");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> courseMenu();
                case 3 -> tutorMenu();
                case 4 -> enrollmentMenu();
                case 5 -> examinationMenu();
                case 6 -> allocationMenu();
                case 0 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Exiting system. Goodbye!");
    }

    private void studentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. View All Students");
        System.out.print("Select option: ");

        int choice = Integer.parseInt(scanner.nextLine());
        try {
            switch (choice) {
                case 1 -> {
                    System.out.print("Student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("First Name: ");
                    String first = scanner.nextLine();
                    System.out.print("Last Name: ");
                    String last = scanner.nextLine();
                    System.out.print("DOB (yyyy-mm-dd): ");
                    String dob = scanner.nextLine();
                    System.out.print("Major: ");
                    String major = scanner.nextLine();
                    System.out.print("Semester: ");
                    int sem = Integer.parseInt(scanner.nextLine());
                    System.out.print("Year: ");
                    int year = Integer.parseInt(scanner.nextLine());

                    Student student = new Student(id, first, last, java.time.LocalDate.parse(dob), major, sem, year, "Active");
                    studentService.addStudent(student);
                    System.out.println("Student added successfully.");
                }
                case 2 -> System.out.println("Update student functionality to be implemented");
                case 3 -> System.out.println("Delete student functionality to be implemented");
                case 4 -> {
                    List<Student> students = studentService.getAllStudents();
                    students.forEach(System.out::println);
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void courseMenu() {
        System.out.println("Course menu not implemented yet.");
    }

    private void tutorMenu() {
        System.out.println("Tutor menu not implemented yet.");
    }

    private void enrollmentMenu() {
        System.out.println("Enrollment menu not implemented yet.");
    }

    private void examinationMenu() {
        System.out.println("Examination menu not implemented yet.");
    }

    private void allocationMenu() {
        System.out.println("Course allocation menu not implemented yet.");
    }

    public static void main(String[] args) {

    try {
        // DAO implementations (database)
        StudentDatabaseDAO studentDAO = new StudentDatabaseDAO();
        CourseDatabaseDAO courseDAO = new CourseDatabaseDAO();
        TutorDatabaseDAO tutorDAO = new TutorDatabaseDAO();
        EnrollmentDatabaseDAO enrollmentDAO = new EnrollmentDatabaseDAO();
        ExaminationResultDatabaseDAO resultDAO = new ExaminationResultDatabaseDAO();
        CourseAllocationDatabaseDAO allocationDAO = new CourseAllocationDatabaseDAO();

        // Service layer
        StudentService studentService = new StudentService(studentDAO);
        CourseService courseService = new CourseService(courseDAO);
        TutorService tutorService = new TutorService(tutorDAO);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentDAO);
        ExaminationResultService resultService = new ExaminationResultService(resultDAO);
        CourseAllocationService allocationService = new CourseAllocationService(allocationDAO);

        // Main UI
        MainAdminUI ui = new MainAdminUI(
                studentService,
                courseService,
                tutorService,
                enrollmentService,
                resultService,
                allocationService
        );

        // Start the menu
        ui.start();

    } catch (Exception e) {
        System.err.println("Error initializing system: " + e.getMessage());
        e.printStackTrace();
    }
}
}
