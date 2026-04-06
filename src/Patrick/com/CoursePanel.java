package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class CoursePanel extends JPanel {

    private CourseService courseService;
    private JTable table;
    private DefaultTableModel tableModel;

    public CoursePanel(CourseService courseService) {
        this.courseService = courseService;

        // ===== PANEL STYLING =====
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250)); // soft gray

        // ===== TITLE =====
        JLabel title = new JLabel("Course Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(33, 150, 243)); // deep blue
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"Course ID", "Course Name", "Credits", "Department"}, 0
        );
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(144, 202, 249)); // sky blue
        table.setSelectionForeground(Color.BLACK);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(30, 136, 229)); // darker blue
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton addButton = createButton("Add Course", new Color(76, 175, 80)); // green
        JButton refreshButton = createButton("Refresh", new Color(96, 125, 139)); // gray-blue

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        addButton.addActionListener(e -> openAddCourseDialog());
        refreshButton.addActionListener(e -> refreshTable());

        // initial load
        refreshTable();
    }

    // ===== BUTTON STYLING =====
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(140, 38));
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    // ===== REFRESH TABLE =====
    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<Course> courses = courseService.getAllCourses();
            for (Course c : courses) {
                tableModel.addRow(new Object[]{
                        c.getCourseId(),
                        c.getCourseName(),
                        c.getCredits(),
                        c.getDepartment()
                });
            }
        } catch (Exception e) {
            showError("Error fetching courses: " + e.getMessage());
        }
    }

    // ===== ADD COURSE =====
    private void openAddCourseDialog() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField creditsField = new JTextField();
        JTextField deptField = new JTextField();

        Object[] message = {
                "Course ID:", idField,
                "Course Name:", nameField,
                "Credits:", creditsField,
                "Department:", deptField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "Add Course",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            try {
                Course c = new Course(
                        idField.getText(),
                        nameField.getText(),
                        Integer.parseInt(creditsField.getText()),
                        deptField.getText()
                );
                courseService.addCourse(c);
                refreshTable();
                showInfo("Course added successfully!");
            } catch (Exception e) {
                showError("Error adding course: " + e.getMessage());
            }
        }
    }

    // ===== MESSAGE DIALOGS =====
    private void showError(String message) {
        UIManager.put("OptionPane.background", new Color(245, 247, 250));
        UIManager.put("Panel.background", new Color(245, 247, 250));
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String message) {
        UIManager.put("OptionPane.background", new Color(245, 247, 250));
        UIManager.put("Panel.background", new Color(245, 247, 250));
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}