package Client;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {
    private String role;

    public LoginUI(String role) {
        this.role = role;
        setTitle("Login - " + role);
        setSize(300, 200);
        setLayout(new GridLayout(4, 1));

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username:"));
        add(userField);
        add(new JLabel("Password:"));
        add(passField);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            LMSClient.login(user, pass, role);
            dispose();
        });

        setVisible(true);
    }
}