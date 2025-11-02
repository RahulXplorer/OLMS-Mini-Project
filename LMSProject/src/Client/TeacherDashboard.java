package Client;

import javax.swing.*;

public class TeacherDashboard extends JFrame {
    public TeacherDashboard(String username) {
        setTitle("Teacher Dashboard");
        setSize(400, 300);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JTextField titleField = new JTextField();
        JTextField descField = new JTextField();
        JButton addBtn = new JButton("Add Course");
        JButton removeBtn = new JButton("Remove Course");

        add(new JLabel("Course Title:"));
        add(titleField);
        add(new JLabel("Description:"));
        add(descField);
        add(addBtn);
        add(removeBtn);

        addBtn.addActionListener(e -> LMSClient.addCourse(titleField.getText(), descField.getText()));
        removeBtn.addActionListener(e -> LMSClient.removeCourse(titleField.getText()));

        setVisible(true);
    }
}