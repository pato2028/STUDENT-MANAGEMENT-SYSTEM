package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TutorPanel extends JPanel {

    private TutorService tutorService;
    private JTable table;
    private DefaultTableModel tableModel;

    public TutorPanel(TutorService tutorService) {
        this.tutorService = tutorService;
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"Tutor ID", "First Name", "Last Name", "Email", "Phone", "Department"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Tutor");
        JButton refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> openAddTutorDialog());
        refreshButton.addActionListener(e -> refreshTable());
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            List<Tutor> tutors = tutorService.getAllTutors();
            for (Tutor t : tutors) {
                tableModel.addRow(new Object[]{
                        t.getTutorId(),
                        t.getFirstName(),
                        t.getLastName(),
                        t.getEmail(),
                        t.getPhone(),
                        t.getDepartment()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching tutors: " + e.getMessage());
        }
    }

    private void openAddTutorDialog() {
        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField deptField = new JTextField();

        Object[] message = {
                "Tutor ID:", idField,
                "First Name:", firstNameField,
                "Last Name:", lastNameField,
                "Email:", emailField,
                "Phone:", phoneField,
                "Department:", deptField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Tutor", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Tutor t = new Tutor(
                        idField.getText(),
                        firstNameField.getText(),
                        lastNameField.getText(),
                        emailField.getText(),
                        phoneField.getText(),
                        deptField.getText()
                );
                tutorService.addTutor(t);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding tutor: " + e.getMessage());
            }
        }
    }
}