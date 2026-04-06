package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class CourseAllocationPanel extends JPanel {

    private CourseAllocationService allocationService;
    private JTable table;
    private DefaultTableModel tableModel;

    public CourseAllocationPanel(CourseAllocationService allocationService) {
        this.allocationService = allocationService;

        // ===== PANEL STYLING =====
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250)); // soft gray

        // ===== TITLE =====
        JLabel title = new JLabel("Course Allocation Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(33, 150, 243)); // deep blue
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new String[]{"Allocation ID", "Tutor ID", "Course ID", "Semester", "Year"}, 0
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

        JButton addButton = createButton("Add Allocation", new Color(76, 175, 80)); // green
        JButton refreshButton = createButton("Refresh", new Color(96, 125, 139)); // gray-blue

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        addButton.addActionListener(e -> openAddAllocationDialog());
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
            List<CourseAllocation> allocations = allocationService.getAllCourseAllocations();
            for (CourseAllocation a : allocations) {
                tableModel.addRow(new Object[]{
                        a.getAllocationId(),
                        a.getTutorId(),
                        a.getCourseId(),
                        a.getSemester(),
                        a.getYear()
                });
            }
        } catch (Exception e) {
            showError("Error fetching allocations: " + e.getMessage());
        }
    }

    // ===== ADD ALLOCATION =====
    private void openAddAllocationDialog() {
        JTextField allocationIdField = new JTextField();
        JTextField tutorIdField = new JTextField();
        JTextField courseIdField = new JTextField();
        JTextField semesterField = new JTextField();
        JTextField yearField = new JTextField();

        Object[] message = {
                "Allocation ID:", allocationIdField,
                "Tutor ID:", tutorIdField,
                "Course ID:", courseIdField,
                "Semester:", semesterField,
                "Year:", yearField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "Add Course Allocation",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            try {
                CourseAllocation a = new CourseAllocation(
                        allocationIdField.getText(),
                        tutorIdField.getText(),
                        courseIdField.getText(),
                        Integer.parseInt(semesterField.getText()),
                        Integer.parseInt(yearField.getText())
                );
                allocationService.addCourseAllocation(a);
                refreshTable();
                showInfo("Course allocation added successfully!");
            } catch (Exception e) {
                showError("Error adding allocation: " + e.getMessage());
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