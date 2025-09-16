import java.io.*;
import java.net.*;

public class ArpClient {
    public static void main(String[] args) {
        String serverIP = "127.0.0.1"; // Localhost
        int port = 5000;

        try (Socket socket = new Socket(serverIP, port);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.print("Enter an IP address: ");
            String ipRequest = console.readLine();

            // Send IP to server
            out.println(ipRequest);

            // Receive response (MAC or error)
            String response = in.readLine();
            System.out.println("Server response: " + response);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
