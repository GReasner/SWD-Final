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
    private final String ipAddress;


    public ClientHandler(Socket socket, LobbyManager lobbyManager) {
        this.socket = socket;
        this.lobbyManager = lobbyManager;
        this.ipAddress = socket.getInetAddress().getHostAddress();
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
            System.out.println("Client disconnected.");
        } finally {
            disconnect();
        }
    }

    private void executeCommand(String message) throws IOException {

        String[] parts;

        if (message.startsWith("CHAT|")) {
            parts = message.split("\\|", 2);
        } else {
            parts = message.split("\\|");
        }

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
        else if (command.equals("GET_PLAYERS")) {
            handleGetPlayers();
        } else if (command.equals("CHAT")) {
            handleChat(parts);
        }


    }

    public void send(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    private void handleGetPlayers(){
        if (currentRoom == null) {
            send("ERROR|Not in a room");
            return;
        }

        send("PLAYERS|" + currentRoom.getPlayersMessage());
    }

    private void handleChat(String[] parts){
        if (player == null || currentRoom == null) {
            send("ERROR|Set name and join room first");
            return;
        }

        if (parts.length < 2) {
            send("ERROR|No chat message");
            return;
        }

        String message = parts[1].trim();
        // clean names for security
        message = message.replace("|", "").replaceAll("\\s+", " ");
        if (message.length() > 200) {
            message = message.substring(0, 200);
        }
        currentRoom.postChat(player, message);
        System.out.println("CHAT| name=" + player.getName() +" ip=" + player.getIpAddress() + " message=" + message);
    }


    private void handleSetName(String[] parts) {
        if (parts.length < 2) {
            send("ERROR|Missing player name");
            return;
        }

        String id = lobbyManager.getNextPlayerId();
        String name = parts[1];

        player = new Player(id, name, false, this, ipAddress);

        System.out.println("Player name set: " + name + " | IP: " + ipAddress);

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
            System.out.println("ERROR| player not in room");
            send("ERROR|Not in a room");
            return;
        }

        if (parts.length < 4) {
            System.out.println("ERROR| invalid click command");
            send("ERROR|CLICK requires side, x, y");
            return;
        }

        BackgroundSide side = BackgroundSide.valueOf(parts[1]);
        double x = Double.parseDouble(parts[2]);
        double y = Double.parseDouble(parts[3]);

        System.out.println("CLICK| player: " + player.getName() + " room=" + currentRoom.getRoomID() + " side=" + side + " x=" + x + " y=" + y);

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
            return;
        }

        if (currentRoom != null) {
            send("ERROR|Already in a room");
            return;
        }

        String roomId = parts[1].trim();
        GameRoom room = lobbyManager.getRoom(roomId);
        if (room == null) {
            send("ERROR|Room not found");
            return;
        }

        boolean joined = room.addPlayer(player);

        if (!joined) {
            send("ERROR|Failed to join room. Game may already be started or full.");
            return;
        }
        currentRoom = room;

        send("JOINED_ROOM|" + room.getRoomID());
        room.sendCurrentState(player);
        room.postMessage("ROOM_UPDATE|" + player.getName() + " joined room " + room.getRoomID());
        room.postLobbyUpdate();

        System.out.println(player.getName() + " joined room: " + room.getRoomID());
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
