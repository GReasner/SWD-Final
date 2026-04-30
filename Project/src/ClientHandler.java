import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private final Socket socket;
    private final LobbyManager lobbyManager;

    private BufferedReader input;
    private PrintWriter output;

    private Player player;

    private GameRoom currentRoom;


    public ClientHandler(Socket socket, LobbyManager lobbyManager) {
        this.socket = socket;
        this.lobbyManager = lobbyManager;
    }


    @Override
    public void run() {
        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void send(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    private void handleLeaveRoom() {
        if (currentRoom != null) {
            currentRoom.removePlayer(player);
            currentRoom = null;
            send("LEFT_ROOM");
        }
    }


    private void disconnect() {
        if (currentRoom != null && player != null) {
            currentRoom.removePlayer(player);
        }

        try {
            socket.close();
        } catch (IOException ignored) {
        }
    }
}
