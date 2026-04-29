import java.net.Socket;

public class ClientHandler implements Runnable{

    private final Socket socket;
    private final LobbyManager lobbyManager;

    private Player player;

    public ClientHandler(Socket socket, LobbyManager lobbyManager) {
        this.socket = socket;
        this.lobbyManager = lobbyManager;
    }


    @Override
    public void run() {

    }
}
