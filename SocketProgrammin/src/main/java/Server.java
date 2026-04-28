import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream; // InputOutput library
import java.net.*; // Network library
import java.util.Arrays;

public class Server {

    final static int PORT = 5000;

    public  static void main(String[] args) throws IOException {

        ServerSocket hostSocket = new ServerSocket(PORT); // Host socket
        // IP +  PORT = Socket\
        System.out.println("----------------------\n"+
                "Socket\n-----------------------");
        System.out.println("IP Address: " + hostSocket.getInetAddress() );
        System.out.println("PORT: " + hostSocket.getLocalPort() +
                "\n---------------------");


        // This become the socket that communicates with the client
        Socket  socket = hostSocket.accept();  //accept waits for the client
        // once client has arrived it creates a separate socket.
        // System.out.println();

        InputStream in = socket.getInputStream(); // From client
        OutputStream out = socket.getOutputStream(); // What is being sent to the client

        byte[] buffer = new byte[1024];
        in.read(buffer);

        System.out.println("Received from client: " + new String(buffer).trim());
    }

}
