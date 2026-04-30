import java.util.List;
import java.util.concurrent.*;

public class GameRoom {

    private String roomID;
    private String theme;
    private int playerCount;
    private int spectatorCount;
    private int roundCount;
    private boolean inProgress; // still running or complete

    private final LobbyManager lobbyManager;

    private GameState state;

    // CopyOnWriteArray from google search / stack overflow
    private final List<Player> players = new CopyOnWriteArrayList<>();
    private final List<Player> spectators = new CopyOnWriteArrayList<>();

    public GameRoom(String roomID, LobbyManager lobbyManager){
        this.roomID = roomID;
        this.lobbyManager = lobbyManager;
    }

    public void postLobbyUpdate() {
        postMessage("LOBBY_UPDATE|" + getLobbyMessage());
    }

    private String getLobbyMessage() {
        StringBuilder builder = new StringBuilder();

        builder.append(roomID).append("|");
        builder.append(theme).append("|");
        builder.append(roundCount).append("/3|");

        for (Player player : players) {
            builder.append(player.getName()).append(",");
        }

        return builder.toString();
    }

    public void postMessage(String message) {
        for (Player player : players) {
            player.send(message);
        }

        for (Player spectator : spectators) {
            spectator.send(message);
        }
    }


    public void removePlayer(Player player) {
        players.remove(player);
        spectators.remove(player);

        postLobbyUpdate();

        if (players.isEmpty()) {
            closeRoom();
        }
    }

    private void closeRoom() {
        state = GameState.OVER;

        lobbyManager.removeRoom(roomID);
    }

    public String getRoomID() {
        return roomID;
    }
    private void setRoomID(String newID){
        this.roomID = newID;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme){
        this.theme = theme;
    }

    public boolean isInProgress() {
        return inProgress;
    }
    private void setInProgress(boolean isInProgress){
        inProgress = isInProgress;
    }

    public int getPlayerCount() {
        return playerCount;
    }
    private void setPlayerCount(int count){
        this.playerCount = count;
    }

    public int getSpectatorCount() {
        return spectatorCount;
    }

    private void setSpectatorCount(int spectatorCount) {
        this.spectatorCount = spectatorCount;
    }

    public int getRoundCount() {
        return roundCount;
    }

    private void setRoundCount(int roundCount) {
        this.roundCount = roundCount;
    }
}
