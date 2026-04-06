package Patrick.com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class TutorPanel extends JPanel {

    private TutorService tutorService;
    private JTable table;
    private DefaultTableModel tableModel;

    public TutorPanel(TutorService tutorService) {

        this.tutorService = tutorService;

        // Main background color
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255)); // light blue background

        // ================= TITLE =================

        JLabel title = new JLabel(
                "Tutor Management System",
                JLabel.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);

        // Deep blue header color
        title.setBackground(new Color(25, 118, 210));

        title.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(title, BorderLayout.NORTH);

        // ================= TABLE =================

        tableModel = new DefaultTableModel(
                new String[]{
                        "Tutor ID",
                        "First Name",
                        "Last Name",
                        "Email",
                        "Phone",
                        "Department"
                }, 0
        );

        table = new JTable(tableModel);

        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(144, 202, 249));

        // Table header styling
        JTableHeader header = table.getTableHeader();

        header.setBackground(new Color(30, 136, 229));
        header.setForeground(Color.WHITE);

        header.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.getViewport().setBackground(Color.WHITE);

        add(scrollPane, BorderLayout.CENTER);

        // ================= BUTTON PANEL =================

        JPanel buttonPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER,
                        20,
                        12
                )
        );

        buttonPanel.setBackground(
                new Color(240, 248, 255)
        );

        JButton addButton =
                createButton(
                        "Add Tutor",
                        new Color(46, 204, 113) // green
                );

        JButton refreshButton =
                createButton(
                        "Refresh",
                        new Color(52, 152, 219) // blue
                );

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ================= EVENTS =================

        refreshTable();

        addButton.addActionListener(
                e -> openAddTutorDialog()
        );

        refreshButton.addActionListener(
                e -> refreshTable()
        );
    }

    // ================= BUTTON STYLE =================

    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        button.setPreferredSize(
                new Dimension(160, 42)
        );

        button.setBorder(
                BorderFactory.createLineBorder(
                        color.darker(),
                        1
                )
        );

        return button;
    }

    // ================= REFRESH TABLE =================

    private void refreshTable() {

        try {

            tableModel.setRowCount(0);

            List<Tutor> tutors =
                    tutorService.getAllTutors();

            for (Tutor t : tutors) {

                tableModel.addRow(
                        new Object[]{

                                t.getTutorId(),
                                t.getFirstName(),
                                t.getLastName(),
                                t.getEmail(),
                                t.getPhone(),
                                t.getDepartment()

                        }
                );

            }

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error fetching tutors: "
                            + e.getMessage()
            );

        }

    }

    // ================= ADD TUTOR =================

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

        int option =
                JOptionPane.showConfirmDialog(
                        this,
                        message,
                        "Add Tutor",
                        JOptionPane.OK_CANCEL_OPTION
                );

        if (option == JOptionPane.OK_OPTION) {

            try {

                Tutor t =
                        new Tutor(
                                idField.getText(),
                                firstNameField.getText(),
                                lastNameField.getText(),
                                emailField.getText(),
                                phoneField.getText(),
                                deptField.getText()
                        );

                tutorService.addTutor(t);

                refreshTable();

            }

            catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error adding tutor: "
                                + e.getMessage()
                );

            }

        }

    }

}