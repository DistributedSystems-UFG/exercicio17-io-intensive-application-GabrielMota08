import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ThreadPerRequestServer {
    public static void main(String[] args) throws IOException {
        int port = 8081;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Multi-threaded (por requisição) iniciado na porta (" + port + ")");

        while (true) {
            Socket clientSocket = serverSocket.accept();
            Thread thread = new Thread(new FileRequestHandler(clientSocket));
            thread.start();
        }
    }
}