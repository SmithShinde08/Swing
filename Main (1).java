import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {

    JTextField idField, nameField, ageField;
    JTextField emailField, phoneField;
    JComboBox<String> courseBox;
    JRadioButton male, female;
    JTable table;
    DefaultTableModel model;

    public Main() {
        setTitle("Student Registration System");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("STUDENT REGISTRATION SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Student Registration Form"));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        courseBox = new JComboBox<>(new String[]{
            "Computer Engineering",
            "Information Technology",
            "Artificial Intelligence",
            "Mechanical Engineering",
            "Civil Engineering"
        });

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);

        form.add(new JLabel("Student ID:"));
        form.add(idField);
        form.add(new JLabel("Student Name:"));
        form.add(nameField);
        form.add(new JLabel("Age:"));
        form.add(ageField);
        form.add(new JLabel("Gender:"));
        form.add(genderPanel);
        form.add(new JLabel("Course:"));
        form.add(courseBox);
        form.add(new JLabel("Email:"));
        form.add(emailField);
        form.add(new JLabel("Phone Number:"));
        form.add(phoneField);

        JButton registerButton = new JButton("Register");
        JButton resetButton = new JButton("Reset");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(registerButton);
        buttonPanel.add(resetButton);

        form.add(buttonPanel);
        form.add(new JLabel(""));
        add(form, BorderLayout.WEST);

        String[] columns = {
            "ID", "Name", "Age", "Gender", "Course", "Email", "Phone"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registered Students"));
        add(scrollPane, BorderLayout.CENTER);

        JButton deleteButton = new JButton("Delete Selected");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);
        add(bottomPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(e -> registerStudent());
        resetButton.addActionListener(e -> resetForm());
        deleteButton.addActionListener(e -> deleteStudent());

        setVisible(true);
    }

    void registerStudent() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        String gender = "";
        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        String course = (String) courseBox.getSelectedItem();

        if (id.isEmpty() || name.isEmpty() || age.isEmpty()
                || email.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            int studentAge = Integer.parseInt(age);
            if (studentAge <= 0) {
                JOptionPane.showMessageDialog(this, "Age must be greater than zero!");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age!");
            return;
        }

        model.addRow(new Object[]{id, name, age, gender, course, email, phone});
        JOptionPane.showMessageDialog(this, "Student Registered Successfully!");
        resetForm();
    }

    void resetForm() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        emailField.setText("");
        phoneField.setText("");
        male.setSelected(false);
        female.setSelected(false);
        courseBox.setSelectedIndex(0);
    }

    void deleteStudent() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!");
        } else {
            model.removeRow(table.convertRowIndexToModel(selectedRow));
            JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
