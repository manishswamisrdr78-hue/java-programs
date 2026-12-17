
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyEvent;

public class StudentMgmtApp {

    // ================= THEME COLORS =================

    private static final Color BLACK =
            new Color(16, 16, 20);

    private static final Color DARK_PANEL =
            new Color(30, 30, 38);

    private static final Color CYAN =
            new Color(0, 229, 255);

    private static final Color PINK =
            new Color(255, 79, 163);

    private static final Color WHITE =
            new Color(245, 245, 245);

    // ================= STUDENT DATA =================

    private String[] colName = {
        "Delete", "ID", "Name", "Age", "Standard"
    };

    private DefaultTableModel studentModel;
    private JTable studentTable;

    private static Object[][] studentList = {
        {false, 1, "Manish", 22, 12}
    };

    // ================= MAIN CONSTRUCTOR =================

    private StudentMgmtApp() {

        JFrame jFrame = new JFrame(
                "Student Management Application"
        );

        jFrame.setSize(750, 500);
        jFrame.setMaximumSize(new Dimension(600, 400));

        jFrame.setDefaultCloseOperation(
                WindowConstants.EXIT_ON_CLOSE
        );

        jFrame.getContentPane().setBackground(BLACK);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.setBackground(BLACK);
        tabbedPane.setForeground(CYAN);
        tabbedPane.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        CreateUpdateStudentPanel createStudentPanel =
                new CreateUpdateStudentPanel();

        ReadDeleteStudentPanel readDeleteStudentPanel =
                new ReadDeleteStudentPanel();

        tabbedPane.addTab(
                "Create Student",
                createStudentPanel
        );

        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        tabbedPane.addTab(
                "Read / Delete Student",
                readDeleteStudentPanel
        );

        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);

        jFrame.setContentPane(tabbedPane);

        jFrame.setLocationRelativeTo(null);
        
        jFrame.setVisible(true);
    }

    // ================= LABEL AND TEXT FIELD =================

    private static JTextField addLabelAndTextField(
            String labelText,
            int yPos,
            Container containingPanel) {

        JLabel label = new JLabel(labelText);

        label.setForeground(PINK);
        label.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        GridBagConstraints labelConstraints =
                new GridBagConstraints();

        labelConstraints.fill = GridBagConstraints.HORIZONTAL;
        labelConstraints.insets =
                new Insets(10, 10, 10, 10);

        labelConstraints.gridx = 0;
        labelConstraints.gridy = yPos;
        labelConstraints.anchor = GridBagConstraints.WEST;

        containingPanel.add(label, labelConstraints);

        JTextField textField = new JTextField();

        textField.setPreferredSize(
                new Dimension(150, 38)
        );

        textField.setBackground(DARK_PANEL);
        textField.setForeground(CYAN);
        textField.setCaretColor(PINK);

        textField.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        textField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(CYAN, 1),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        GridBagConstraints textConstraints =
                new GridBagConstraints();

        textConstraints.fill = GridBagConstraints.HORIZONTAL;
        textConstraints.insets =
                new Insets(10, 10, 10, 10);

        textConstraints.gridx = 1;
        textConstraints.gridy = yPos;
        textConstraints.weightx = 1.0;

        containingPanel.add(textField, textConstraints);

        return textField;
    }

    // ================= BUTTON =================

    private static JButton addButton(
            String btnText,
            int yPos,
            Container containingPanel) {

        JButton button = new JButton(btnText);

        button.setPreferredSize(
                new Dimension(190, 42)
        );

        button.setBackground(CYAN);
        button.setForeground(BLACK);

        button.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        button.setFocusPainted(false);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                BorderFactory.createLineBorder(CYAN, 2)
        );

        GridBagConstraints constraints =
                new GridBagConstraints();

        constraints.gridx = 0;
        constraints.gridy = yPos;

        constraints.gridwidth = 2;
        constraints.anchor = GridBagConstraints.CENTER;

        constraints.fill = GridBagConstraints.NONE;

        constraints.insets =
                new Insets(20, 10, 10, 10);

        containingPanel.add(button, constraints);

        return button;
    }

    // ================= CREATE STUDENT PANEL =================

    public class CreateUpdateStudentPanel extends JPanel {

        private JTextField idTextField;
        private JTextField nameTextField;
        private JTextField ageTextField;
        private JTextField stdTextField;

        CreateUpdateStudentPanel() {

            setBackground(BLACK);

            setBorder(
                    new EmptyBorder(30, 40, 30, 40)
            );

            setLayout(new GridBagLayout());

            idTextField = addLabelAndTextField(
                    "Student ID :", 0, this
            );

            nameTextField = addLabelAndTextField(
                    "Student Name :", 1, this
            );

            ageTextField = addLabelAndTextField(
                    "Student Age :", 2, this
            );

            stdTextField = addLabelAndTextField(
                    "Standard :", 3, this
            );

            JButton createStudentBtn = addButton(
                    "CREATE STUDENT", 4, this
            );

            createStudentBtn.addActionListener(
                    e -> createStudent()
            );
        }

        // ================= CREATE STUDENT METHOD =================

        private void createStudent() {

            try {

                String name =
                        nameTextField.getText().trim();

                if (name.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter student name."
                    );

                    nameTextField.requestFocus();
                    return;
                }

                int studentId = Integer.parseInt(
                        idTextField.getText().trim()
                );

                int studentAge = Integer.parseInt(
                        ageTextField.getText().trim()
                );

                int studentStd = Integer.parseInt(
                        stdTextField.getText().trim()
                );

                // Validate values

                if (studentId <= 0 ||
                    studentAge <= 0 ||
                    studentStd <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "ID, Age and Standard must be positive numbers."
                    );

                    return;
                }

                // Check duplicate ID

                for (int i = 0;
                     i < studentModel.getRowCount(); i++) {

                    int existingId = (Integer)
                            studentModel.getValueAt(i, 1);

                    if (existingId == studentId) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Student ID already exists!"
                        );

                        return;
                    }
                }

                // Create student record

                Object[] studentData = {
                    false,
                    studentId,
                    name,
                    studentAge,
                    studentStd
                };

                studentModel.addRow(studentData);

                // Clear fields

                idTextField.setText("");
                nameTextField.setText("");
                ageTextField.setText("");
                stdTextField.setText("");

                JOptionPane.showMessageDialog(
                        this,
                        "Student created successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                idTextField.requestFocus();

            } catch (NumberFormatException exception) {

                JOptionPane.showMessageDialog(
                        this,
                        "ID, Age and Standard must be valid numbers.",
                        "Invalid Details",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // ================= READ / DELETE PANEL =================

    public class ReadDeleteStudentPanel extends JPanel {

        ReadDeleteStudentPanel() {

            setLayout(new BorderLayout(10, 10));

            setBackground(BLACK);

            setBorder(
                    new EmptyBorder(15, 15, 15, 15)
            );

            // Create table model

            studentModel = new DefaultTableModel(
                    studentList,
                    colName
            ) {

                @Override
                public Class<?> getColumnClass(int column) {

                    switch (column) {

                        case 0:
                            return Boolean.class;

                        case 1:
                        case 3:
                        case 4:
                            return Integer.class;

                        case 2:
                            return String.class;

                        default:
                            return Object.class;
                    }
                }

                @Override
                public boolean isCellEditable(
                        int row, int column) {

                    return column == 0;
                }
            };

            // Create JTable

            studentTable = new JTable(studentModel);

            studentTable.setRowHeight(32);

            studentTable.setBackground(DARK_PANEL);
            studentTable.setForeground(CYAN);

            studentTable.setFont(
                    new Font("Arial", Font.PLAIN, 14)
            );

            studentTable.setGridColor(PINK);

            studentTable.setSelectionBackground(PINK);
            studentTable.setSelectionForeground(BLACK);

            studentTable.setShowGrid(true);

            studentTable.setFillsViewportHeight(true);

            studentTable.setAutoResizeMode(
                    JTable.AUTO_RESIZE_ALL_COLUMNS
            );

            // Table Header

            studentTable.getTableHeader().setBackground(CYAN);

            studentTable.getTableHeader().setForeground(BLACK);

            studentTable.getTableHeader().setFont(
                    new Font("Arial", Font.BOLD, 14)
            );

            studentTable.getTableHeader().setPreferredSize(
                    new Dimension(0, 38)
            );

            studentTable.getTableHeader().setReorderingAllowed(
                    false
            );

            // Scroll Pane

            JScrollPane scrollPane =
                    new JScrollPane(studentTable);

            scrollPane.getViewport().setBackground(DARK_PANEL);

            scrollPane.setBorder(
                    BorderFactory.createLineBorder(PINK, 1)
            );

            add(scrollPane, BorderLayout.CENTER);

            // Delete Button

            JButton deleteButton = new JButton(
                    "DELETE SELECTED STUDENTS"
            );

            deleteButton.setPreferredSize(
                    new Dimension(250, 42)
            );

            deleteButton.setBackground(PINK);
            deleteButton.setForeground(BLACK);

            deleteButton.setFont(
                    new Font("Arial", Font.BOLD, 14)
            );

            deleteButton.setFocusPainted(false);

            deleteButton.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            deleteButton.setBorder(
                    BorderFactory.createLineBorder(PINK, 2)
            );

            deleteButton.addActionListener(
                    e -> deleteStudent()
            );

            JPanel buttonPanel = new JPanel();

            buttonPanel.setBackground(BLACK);

            buttonPanel.setBorder(
                    new EmptyBorder(10, 0, 0, 0)
            );

            buttonPanel.add(deleteButton);

            add(buttonPanel, BorderLayout.SOUTH);
        }

        // ================= DELETE STUDENT METHOD =================

        private void deleteStudent() {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete selected students?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            int deletedCount = 0;

            // Delete rows from bottom to top

            for (int i = studentModel.getRowCount() - 1;
                 i >= 0; i--) {

                Boolean checked = (Boolean)
                        studentModel.getValueAt(i, 0);

                if (Boolean.TRUE.equals(checked)) {

                    studentModel.removeRow(i);
                    deletedCount++;
                }
            }

            if (deletedCount > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        deletedCount + " student(s) deleted successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select at least one student to delete."
                );
            }
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new StudentMgmtApp()
        );
    }
}
