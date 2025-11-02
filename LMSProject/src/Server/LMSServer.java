package Server;

import java.io.*;
import java.net.*;

public class LMSServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server started. Waiting for clients...");
            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler extends Thread {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private DatabaseHandler db;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        db = new DatabaseHandler();
    }

    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            String command = in.readLine();

            if (command.equals("LOGIN")) {
                String username = in.readLine();
                String password = in.readLine();
                String role = in.readLine();

                if (db.validateUser(username, password, role)) {
                    out.println("SUCCESS");
                    if (role.equals("student")) {
                        for (String course : db.getAllCourses()) {
                            out.println(course);
                        }
                        out.println("END");
                    }
                } else {
                    out.println("FAIL");
                }
            } else if (command.equals("ENROLL")) {
                String username = in.readLine();
                String courseTitle = in.readLine();
                boolean success = db.enrollCourse(username, courseTitle);
                out.println(success ? "ENROLL_SUCCESS" : "ENROLL_FAIL");
            } else if (command.equals("UNENROLL")) {
                String username = in.readLine();
                String courseTitle = in.readLine();
                boolean success = db.unenrollCourse(username, courseTitle);
                out.println(success ? "UNENROLL_SUCCESS" : "UNENROLL_FAIL");
            } else if (command.equals("ADD_COURSE")) {
                String title = in.readLine();
                String description = in.readLine();
                boolean success = db.addCourse(title, description);
                out.println(success ? "ADD_SUCCESS" : "ADD_FAIL");
            } else if (command.equals("REMOVE_COURSE")) {
                String title = in.readLine();
                boolean success = db.removeCourse(title);
                out.println(success ? "REMOVE_SUCCESS" : "REMOVE_FAIL");
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}