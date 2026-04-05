package Patrick.com;

import javax.swing.*;
import java.awt.*;

public class MainAdminGUI extends JFrame {

    private StudentService studentService;
    private CourseService courseService;
    private TutorService tutorService;
    private EnrollmentService enrollmentService;
    private ExaminationResultService resultService;
    private CourseAllocationService allocationService;

    public MainAdminGUI(StudentService studentService,
                        CourseService courseService,
                        TutorService tutorService,
                        EnrollmentService enrollmentService,
                        ExaminationResultService resultService,
                        CourseAllocationService allocationService) {

        this.studentService = studentService;
        this.courseService = courseService;
        this.tutorService = tutorService;
        this.enrollmentService = enrollmentService;
        this.resultService = resultService;
        this.allocationService = allocationService;

        setTitle("Student Records Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Students", new StudentPanel(studentService));
        tabbedPane.addTab("Courses", new CoursePanel(courseService));
        tabbedPane.addTab("Tutors", new TutorPanel(tutorService));
        tabbedPane.addTab("Enrollments", new EnrollmentPanel(enrollmentService));
        tabbedPane.addTab("Examination Results", new ExaminationResultPanel(resultService));
        tabbedPane.addTab("Course Allocations", new CourseAllocationPanel(allocationService));

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        try {
            // Instantiate DAOs
            StudentDatabaseDAO studentDAO = new StudentDatabaseDAO();
            CourseDatabaseDAO courseDAO = new CourseDatabaseDAO();
            TutorDatabaseDAO tutorDAO = new TutorDatabaseDAO();
            EnrollmentDatabaseDAO enrollmentDAO = new EnrollmentDatabaseDAO();
            ExaminationResultDatabaseDAO resultDAO = new ExaminationResultDatabaseDAO();
            CourseAllocationDatabaseDAO allocationDAO = new CourseAllocationDatabaseDAO();

            // Instantiate Services
            StudentService studentService = new StudentService(studentDAO);
            CourseService courseService = new CourseService(courseDAO);
            TutorService tutorService = new TutorService(tutorDAO);
            EnrollmentService enrollmentService = new EnrollmentService(enrollmentDAO);
            ExaminationResultService resultService = new ExaminationResultService(resultDAO);
            CourseAllocationService allocationService = new CourseAllocationService(allocationDAO);

            // Launch GUI
            SwingUtilities.invokeLater(() -> {
                MainAdminGUI gui = new MainAdminGUI(
                        studentService, courseService, tutorService,
                        enrollmentService, resultService, allocationService
                );
                gui.setVisible(true);
            });

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Error initializing system: " + e.getMessage(),
                    "Initialization Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}