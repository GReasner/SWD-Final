import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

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

            send("CONNECTED");

            String message;
            while ((message = input.readLine()) != null) {
                executeCommand(message);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void executeCommand(String message) throws IOException {

        String[] parts = message.split("\\|");

        String command = parts[0];

        if (command.equals("CREATE_ROOM")) {
            handleCreateRoom();

        } else if (command.equals("GET_ROOMS")) {
            handleGetRooms();

        } else if (command.equals("SPECTATE_ROOM")) {
            handleSpectateRoom(parts);

        } else if (command.equals("JOIN_ROOM")) {
            handleJoinRoom(parts);

        } else if (command.equals("LEAVE_ROOM")){
            handleLeaveRoom();

        } else if (command.equals("START_GAME")) {
            handleStartGame();

        } else if (command.equals("CLICK")) {
            handleClick(parts);
        }
        else if (command.equals("SET_NAME")) {
            handleSetName(parts);
        }


    }

    public void send(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    private void handleSetName(String[] parts) {
        if (parts.length < 2) {
            send("ERROR|Missing player name");
            return;
        }

        String id = lobbyManager.getNextPlayerId();
        String name = parts[1];

        player = new Player(id, name, false, this);

        send("NAME_SET|" + id + "|" + name);
    }

    private void handleCreateRoom(){
        if (player == null) {
            send("ERROR|Set name first");
            return;
        }

        currentRoom = lobbyManager.createRoom(player);

        send("ROOM_CREATED|" + currentRoom.getRoomID());
        currentRoom.postLobbyUpdate();

    }

    private void handleClick(String[] parts) {
        if (currentRoom == null) {
            send("ERROR|Not in a room");
            return;
        }

        if (parts.length < 4) {
            send("ERROR|CLICK requires side, x, y");
            return;
        }

        BackgroundSide side = BackgroundSide.valueOf(parts[1]);
        double x = Double.parseDouble(parts[2]);
        double y = Double.parseDouble(parts[3]);

        currentRoom.handleClick(player, side, x, y);
    }

    private void handleStartGame(){
        if (currentRoom == null) {
            send("ERROR|Not in a room");
            return;
        }

        currentRoom.startGame(player);
    }

    private void handleGetRooms(){

        send("ROOM_LIST|" + lobbyManager.getRoomListMessage());

    }

    private void handleJoinRoom(String[] parts){
        if (player == null) {
            send("ERROR|Set name first");
            return;
        }

        if (parts.length < 2) {
            send("ERROR|Missing room ID");
        }
    }

    private void handleSpectateRoom(String[] parts) {
        if (player == null) {
            send("ERROR|Set name first");
            return;
        }

        if (parts.length < 2) {
            send("ERROR|Missing room ID");
            return;
        }

        GameRoom room = lobbyManager.getRoom(parts[1]);

        if (room == null) {
            send("ERROR|Room not found");
            return;
        }

        room.addSpectator(player);
        currentRoom = room;

        send("SPECTATING_ROOM|" + room.getRoomID());
        room.sendCurrentState(player);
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
