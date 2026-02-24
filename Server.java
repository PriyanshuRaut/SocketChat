import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(8080);

        try {
            System.out.println("Server has started on 127.0.0.1:8080.\nWaiting for a connection...");
            Socket host = server.accept();
            System.out.println("A client connected.");

            InputStream in = host.getInputStream();
            OutputStream out = host.getOutputStream();

            Scanner clientReader = new Scanner(in, "UTF-8");

            Scanner keyboard = new Scanner(System.in);

            while (true) {

                String msg = clientReader.nextLine();
                System.out.println("Client: " + msg);

                System.out.print("You: ");
                String reply = keyboard.nextLine();

                out.write((reply + "\n").getBytes("UTF-8"));
                out.flush();
            }

        } catch (Exception e) {
            System.out.println("An error has occurred: " + e);
        }
    }
}