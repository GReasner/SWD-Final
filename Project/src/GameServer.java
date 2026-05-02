
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.*;

public class GameServer {

    private final int port;
    private final LobbyManager lobbyManager;
    private final ExecutorService clientPool;

    public GameServer(int port) {
        this.port = port;
        this.lobbyManager = new LobbyManager();
        this.clientPool = Executors.newCachedThreadPool();
    }

    public void runServer() {
        try (ServerSocket serverSocket= new ServerSocket(port)){
            System.out.println("Running on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                ClientHandler handler = new ClientHandler(clientSocket, lobbyManager);
                clientPool.submit(handler);
            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }finally {
            clientPool.shutdown();
        }
    }
}
