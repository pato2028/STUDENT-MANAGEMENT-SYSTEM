package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CourseAllocationPanel extends JPanel {

    private CourseAllocationService allocationService;
    private JTable table;
    private DefaultTableModel tableModel;

    public CourseAllocationPanel(CourseAllocationService allocationService) {
        this.allocationService = allocationService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"Allocation ID", "Tutor ID", "Course ID", "Semester", "Year"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Allocation");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> openAddAllocationDialog());
        refreshButton.addActionListener(e -> refreshTable());
    }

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
            JOptionPane.showMessageDialog(this, "Error fetching allocations: " + e.getMessage());
        }
    }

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

        int option = JOptionPane.showConfirmDialog(this, message, "Add Course Allocation", JOptionPane.OK_CANCEL_OPTION);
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
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding allocation: " + e.getMessage());
            }
        }
    }
}