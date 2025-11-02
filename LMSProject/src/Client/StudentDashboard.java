package Client;

import javax.swing.*;
import java.util.List;

public class StudentDashboard extends JFrame {
    public StudentDashboard(String username, List<String> allCourses, List<String> enrolledCourses) {
        setTitle("Student Dashboard");
        setSize(400, 300);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JComboBox<String> courseBox = new JComboBox<>(allCourses.toArray(new String[0]));
        JButton enrollBtn = new JButton("Enroll");
        JButton unenrollBtn = new JButton("Unenroll");

        enrollBtn.addActionListener(e -> LMSClient.enrollCourse(username, (String) courseBox.getSelectedItem()));
        unenrollBtn.addActionListener(e -> LMSClient.unenrollCourse(username, (String) courseBox.getSelectedItem()));

        add(new JLabel("Select Course:"));
        add(courseBox);
        add(enrollBtn);
        add(unenrollBtn);

        setVisible(true);
    }
}