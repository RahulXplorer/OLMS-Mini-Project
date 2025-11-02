package Server;

import java.sql.*;
import java.util.*;

public class DatabaseHandler {
    private Connection conn;

    public DatabaseHandler() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/online_lms", "root", "12345"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean validateUser(String username, String password, String role) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=? AND role=?"
            );
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getAllCourses() {
        List<String> list = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT title FROM courses");
            while (rs.next()) {
                list.add(rs.getString("title"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean enrollCourse(String username, String courseTitle) {
        try {
            int userId = getUserId(username);
            int courseId = getCourseId(courseTitle);
            if (userId == -1 || courseId == -1) return false;

            PreparedStatement enroll = conn.prepareStatement(
                "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)"
            );
            enroll.setInt(1, userId);
            enroll.setInt(2, courseId);
            enroll.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean unenrollCourse(String username, String courseTitle) {
        try {
            int userId = getUserId(username);
            int courseId = getCourseId(courseTitle);
            if (userId == -1 || courseId == -1) return false;

            PreparedStatement unenroll = conn.prepareStatement(
                "DELETE FROM enrollments WHERE student_id=? AND course_id=?"
            );
            unenroll.setInt(1, userId);
            unenroll.setInt(2, courseId);
            unenroll.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean addCourse(String title, String description) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO courses (title, description) VALUES (?, ?)"
            );
            stmt.setString(1, title);
            stmt.setString(2, description);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean removeCourse(String title) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                "DELETE FROM courses WHERE title=?"
            );
            stmt.setString(1, title);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    private int getUserId(String username) throws SQLException {
        PreparedStatement stmt = conn.prepareStatement("SELECT id FROM users WHERE username=?");
        stmt.setString(1, username);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("id") : -1;
    }

    private int getCourseId(String title) throws SQLException {
        PreparedStatement stmt = conn.prepareStatement("SELECT id FROM courses WHERE title=?");
        stmt.setString(1, title);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getInt("id") : -1;
    }
}