import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SingleThreadedServer {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server Single-threaded iniciado (" + port + ")");

        while (true) {
            Socket clientSocket = serverSocket.accept();
            FileRequestHandler handler = new FileRequestHandler(clientSocket);
            handler.run(); 
        }
    }
}