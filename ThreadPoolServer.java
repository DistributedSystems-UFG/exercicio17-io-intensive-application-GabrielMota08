import java.io.IOException;
import java.net.ServerSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolServer implements Runnable {
    private final ServerSocket serverSocket;
    private final ExecutorService pool;

    public ThreadPoolServer(int port, int poolSize) throws IOException {
        serverSocket = new ServerSocket(port);
        pool = Executors.newFixedThreadPool(poolSize);
        System.out.println("Thread Pool iniciado na porta (" + port + ")");
    }

    public void run() { 
        try {
            for (;;) {
                pool.execute(new FileRequestHandler(serverSocket.accept()));
            }
        } catch (IOException ex) {
            pool.shutdown();
        }
    }

    public static void main(String[] args) throws IOException {
        ThreadPoolServer server = new ThreadPoolServer(8082, 10);
        new Thread(server).start();
    }
}