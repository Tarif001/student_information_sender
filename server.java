import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

public class StudentServer {
    public static void main(String[] args) {
        int port = 5000;
        
        // Collections to store data as requested
        HashMap<Integer, Integer[]> studentMarksMap = new HashMap<>();
        // Using a fixed size array for names (adjust size as needed for the lab)
        String[] studentNames = new String[100]; 
        int studentCount = 0;

        System.out.println("Server is starting and listening on port " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                    
                    System.out.println("\nNew client connected: " + clientSocket.getRemoteSocketAddress());

                    String receivedData = in.readLine();
                    if (receivedData != null) {
                        // Parsing the comma-separated data
                        String[] tokens = receivedData.split(",");
                        int id = Integer.parseInt(tokens[0]);
                        String name = tokens[1];
                        int mark1 = Integer.parseInt(tokens[2]);
                        int mark2 = Integer.parseInt(tokens[3]);

                        // 1. Store in HashMap<Integer, Integer[]>
                        Integer[] marks = {mark1, mark2};
                        studentMarksMap.put(id, marks);

                        // 2. Store Name in Array
                        if (studentCount < studentNames.length) {
                            studentNames[studentCount] = name;
                            studentCount++;
                        }

                        // 3. Display all received records on the console
                        System.out.println("--- Current Student Records on Server ---");
                        int index = 0;
                        for (Map.Entry<Integer, Integer[]> entry : studentMarksMap.entrySet()) {
                            Integer currentId = entry.getKey();
                            Integer[] currentMarks = entry.getValue();
                            String currentName = (index < studentCount) ? studentNames[index] : "Unknown";
                            
                            System.out.println("ID: " + currentId + 
                                               " | Name: " + currentName + 
                                               " | Marks: [" + currentMarks[0] + ", " + currentMarks[1] + "]");
                            index++;
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Error handling client: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}