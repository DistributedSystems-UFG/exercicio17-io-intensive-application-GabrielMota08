import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.List;

class FileRequestHandler implements Runnable {
    private final Socket socket;

    public FileRequestHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String request = in.readLine();
            
            if (request != null && request.trim().equalsIgnoreCase("READ")) {
                Path filePath = Paths.get("dados.txt");
                if (Files.exists(filePath)) {
                    List<String> lines = Files.readAllLines(filePath);
                    for (String line : lines) {
                        out.println(line);
                    }
                } else {
                    out.println("Arquivo não encontrado");
                }
            }
        } catch (IOException e) {
            System.err.println("Erro na comunicação com o cliente: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Erro");
            }
        }
    }
}