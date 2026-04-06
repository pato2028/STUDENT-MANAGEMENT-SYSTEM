package Patrick.com;

import javax.swing.*;
import java.awt.*;

public class MainAdminGUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    // Services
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
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createTopbar(), BorderLayout.NORTH);

        initContent();
    }

    // ===== CONTENT AREA =====
    private void initContent() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(createDashboardPanel(), "dashboard");
        contentPanel.add(new StudentPanel(studentService), "students");
        contentPanel.add(new CoursePanel(courseService), "courses");
        contentPanel.add(new TutorPanel(tutorService), "tutors");
        contentPanel.add(new EnrollmentPanel(enrollmentService), "enrollments");
        contentPanel.add(new ExaminationResultPanel(resultService), "results");
        contentPanel.add(new CourseAllocationPanel(allocationService), "allocations");

        add(contentPanel, BorderLayout.CENTER);
    }

    // ===== SIDEBAR =====
    private JPanel createSidebar() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(220, 0));
        panel.setBackground(new Color(18, 24, 38));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("StudMS");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(title);

        panel.add(createNavButton("Dashboard", "dashboard"));
        panel.add(createNavButton("Students", "students"));
        panel.add(createNavButton("Courses", "courses"));
        panel.add(createNavButton("Tutors", "tutors"));
        panel.add(createNavButton("Enrollments", "enrollments"));
        panel.add(createNavButton("Results", "results"));
        panel.add(createNavButton("Allocations", "allocations"));

        return panel;
    }

    private JButton createNavButton(String text, String panelName) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(18, 24, 38));
        btn.setForeground(Color.LIGHT_GRAY);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        btn.setHorizontalAlignment(SwingConstants.LEFT);

        btn.addActionListener(e -> cardLayout.show(contentPanel, panelName));

        return btn;
    }

    // ===== TOPBAR =====
    private JPanel createTopbar() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(24, 32, 47));
        panel.setPreferredSize(new Dimension(0, 60));

        JLabel title = new JLabel("Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JTextField search = new JTextField(" Search...");
        search.setPreferredSize(new Dimension(200, 30));

        JButton addBtn = new JButton("+ Add");

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.add(search);
        right.add(addBtn);

        panel.add(title, BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);

        return panel;
    }

    // ===== DASHBOARD WITH REAL DATA =====
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(15, 23, 42));

        try {
            panel.add(createCard("Students",
                    String.valueOf(studentService.getAllStudents().size())));

            panel.add(createCard("Tutors",
                    String.valueOf(tutorService.getAllTutors().size())));

            panel.add(createCard("Courses",
                    String.valueOf(courseService.getAllCourses().size())));

            panel.add(createCard("Enrollments",
                    String.valueOf(enrollmentService.getAllEnrollments().size())));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return panel;
    }

    private JPanel createCard(String title, String value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(30, 41, 59));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel t = new JLabel(title);
        t.setForeground(Color.GRAY);

        JLabel v = new JLabel(value);
        v.setForeground(Color.WHITE);
        v.setFont(new Font("Segoe UI", Font.BOLD, 22));

        card.add(t);
        card.add(v);

        return card;
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        StudentService studentService = new StudentService(new StudentDatabaseDAO());
        CourseService courseService = new CourseService(new CourseDatabaseDAO());
        TutorService tutorService = new TutorService(new TutorDatabaseDAO());
        EnrollmentService enrollmentService = new EnrollmentService(new EnrollmentDatabaseDAO());
        ExaminationResultService resultService = new ExaminationResultService(new ExaminationResultDatabaseDAO());
        CourseAllocationService allocationService = new CourseAllocationService(new CourseAllocationDatabaseDAO());

        SwingUtilities.invokeLater(() -> {
            new MainAdminGUI(
                    studentService, courseService, tutorService,
                    enrollmentService, resultService, allocationService
            ).setVisible(true);
        });
    }
}