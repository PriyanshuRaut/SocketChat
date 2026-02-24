import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket client = new Socket("127.0.0.1", 8080);
        System.out.println("Joined as a client");

        InputStream in = client.getInputStream();
        OutputStream out = client.getOutputStream();

        Scanner serverReader = new Scanner(in, "UTF-8");
        Scanner keyboard = new Scanner(System.in);

        while (true) {

            System.out.print("You: ");
            String msg = keyboard.nextLine();
            out.write((msg + "\n").getBytes("UTF-8"));
            out.flush();

            String reply = serverReader.nextLine();
            System.out.println("Server: " + reply);
        }
    }
}