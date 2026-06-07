import java.io.*;
import java.net.*;
import java.util.Scanner;

public class StudentClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // Server running on local machine
        int port = 5000;

        try (Socket socket = new Socket(serverAddress, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.summary)) {

            System.out.println("Connected to the Student Info Server.");

            // Input Student Details
            System.out.print("Enter Student ID (Integer): ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Marks 1: ");
            int mark1 = scanner.nextInt();
            System.out.print("Enter Marks 2: ");
            int mark2 = scanner.nextInt();

            // Send data to server as a comma-separated string
            // Format: ID,Name,Mark1,Mark2
            String dataToSend = id + "," + name + "," + mark1 + "," + mark2;
            out.println(dataToSend);
            
            System.out.println("Student data sent successfully!");

        } catch (IOException e) {
            System.err.println("Client Error: " + e.getMessage());
        }
    }
}