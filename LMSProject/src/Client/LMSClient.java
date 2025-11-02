package Client;

import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class LMSClient {
    public static void login(String username, String password, String role) {
        try (Socket socket = new Socket("localhost", 5000)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("LOGIN");
            out.println(username);
            out.println(password);
            out.println(role);

            String response = in.readLine();
            if (response.equals("SUCCESS")) {
                if (role.equals("student")) {
                    List<String> allCourses = new ArrayList<>();
                    List<String> enrolledCourses = new ArrayList<>();
                    String line;
                    while (!(line = in.readLine()).equals("END")) {
                        allCourses.add(line);
                    }
                    new StudentDashboard(username, allCourses, enrolledCourses);
                } else {
                    new TeacherDashboard(username);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Login failed!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void enrollCourse(String username, String course) {
        // send ENROLL request to server
    }

    public static void unenrollCourse(String username, String course) {
        // send UNENROLL request to server
    }

    public static void addCourse(String title, String desc) {
        // send ADD_COURSE request to server
    }

    public static void removeCourse(String title) {
        // send REMOVE_COURSE request to server
    }
}