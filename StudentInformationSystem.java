import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentInformationSystem extends JFrame {

    JTextField txtId, txtName, txtAge, txtCourse;
    JButton btnAdd, btnUpdate, btnDelete, btnClear;
    JTable table;
    DefaultTableModel model;

    ArrayList<Student> students = new ArrayList<>();

    public StudentInformationSystem() {

        setTitle("Student Information System");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== Input Panel =====
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        panel.add(txtAge);

        panel.add(new JLabel("Course:"));
        txtCourse = new JTextField();
        panel.add(txtCourse);

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnClear);

        // ===== Table =====
        model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Course"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(panel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // ===== Button Actions =====

        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row, 0).toString());
                txtName.setText(model.getValueAt(row, 1).toString());
                txtAge.setText(model.getValueAt(row, 2).toString());
                txtCourse.setText(model.getValueAt(row, 3).toString());
            }
        });
    }

    // ===== Methods =====

    void addStudent() {
        String id = txtId.getText();
        String name = txtName.getText();
        int age = Integer.parseInt(txtAge.getText());
        String course = txtCourse.getText();

        Student s = new Student(id, name, age, course);
        students.add(s);
        model.addRow(new Object[]{id, name, age, course});
        clearFields();
    }

    void updateStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.setValueAt(txtId.getText(), row, 0);
            model.setValueAt(txtName.getText(), row, 1);
            model.setValueAt(txtAge.getText(), row, 2);
            model.setValueAt(txtCourse.getText(), row, 3);
        }
    }

    void deleteStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.removeRow(row);
        }
    }

    void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtCourse.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentInformationSystem().setVisible(true);
        });
    }
}

// ===== Student Class =====
class Student {
    String id, name;
    int age;
    String course;

    Student(String id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }
}
