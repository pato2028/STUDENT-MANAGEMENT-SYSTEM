package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CoursePanel extends JPanel {

    private CourseService courseService;
    private JTable table;
    private DefaultTableModel tableModel;

    public CoursePanel(CourseService courseService) {
        this.courseService = courseService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"Course ID", "Course Name", "Credits", "Department"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Course");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> openAddCourseDialog());
        refreshButton.addActionListener(e -> refreshTable());
    }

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
            JOptionPane.showMessageDialog(this, "Error fetching courses: " + e.getMessage());
        }
    }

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

        int option = JOptionPane.showConfirmDialog(this, message, "Add Course", JOptionPane.OK_CANCEL_OPTION);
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
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding course: " + e.getMessage());
            }
        }
    }
}