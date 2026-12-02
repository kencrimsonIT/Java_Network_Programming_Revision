package Test_1.Task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private static final int PORT = 1080;
    private static final String HOST = "localhost";

    private BufferedReader netIn, userIn;
    private PrintWriter netOut;
    private Socket socket;

    public Client() throws IOException {
        this.socket = new Socket(HOST, PORT);
        this.netIn = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        this.userIn = new BufferedReader(new InputStreamReader(System.in));
        this.netOut = new PrintWriter(this.socket.getOutputStream(), true);
    }

    public void main_process() throws IOException {
        String greeting = netIn.readLine();
        System.out.println(greeting);
        readUntilPrompt();

        while (true) {
            String command = userIn.readLine();
            if (command == null) break; //User not type command -> Break the loop

            netOut.println(command);

            //User type 'QUIT'
            if (command.trim().equalsIgnoreCase("QUIT")) {
                System.out.println(netIn.readLine());
                break;
            }
            readUntilPrompt();
        }
        this.socket.close();
    }

    private void readUntilPrompt() throws IOException {
        String line;
        while ((line = netIn.readLine()) != null) {
            if (line.equalsIgnoreCase(">")) {
                System.out.print("> ");
                return; //Continuous loop
            }
            System.out.println(line);
        }
    }

    static void main(String[] args) {
        try {
            Client client = new Client();
            client.main_process();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
