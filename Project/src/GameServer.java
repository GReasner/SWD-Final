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

}
