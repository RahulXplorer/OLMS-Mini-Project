package Client;

import javax.swing.*;
import java.awt.*;

public class MainUI extends JFrame {
    public MainUI() {
        setTitle("OLMS Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        JButton studentBtn = new JButton("Login as Student");
        JButton teacherBtn = new JButton("Login as Teacher");

        studentBtn.addActionListener(e -> new LoginUI("student"));
        teacherBtn.addActionListener(e -> new LoginUI("teacher"));

        add(new JLabel("Select Role:", SwingConstants.CENTER));
        add(studentBtn);
        add(teacherBtn);

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainUI();
    }
}