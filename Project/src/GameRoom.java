import java.awt.geom.Point2D;
import java.util.*;
import java.util.concurrent.*;

public class GameRoom {

    private String roomID;
    private String theme;
    private int playerCount;
    private int spectatorCount;
    private int roundCount;
    private boolean inProgress; // still running or complete

    private final ThemeType themeType;
    private String currentBackgroundId;
    private String currentBackgroundPath;
    private RoundState currentRoundState;

    private final LobbyManager lobbyManager;

    private GameState state;

    private final List<Player> players;
    private final List<Player> spectators;
    private final List<ActiveSprite> activeSprites;

    //timer from google search AI result
    private Timer roundTimer;

    public GameRoom(String roomID, LobbyManager lobbyManager, ThemeType themeType){
        this.roomID = roomID;
        this.lobbyManager = lobbyManager;
        this.themeType = themeType;

        // CopyOnWriteArray from google search / stack overflow
        this.players = new CopyOnWriteArrayList<>();
        this.spectators = new CopyOnWriteArrayList<>();

        this.activeSprites = new CopyOnWriteArrayList<>();


        this.state = GameState.WAITING;
        this.roundCount = 0;
    }

    // Added add player method, only adds if game has not started.
    public boolean addPlayer(Player player)
    {
        if(state != GameState.WAITING)
        {
            return false;
        }

        players.add(player);
        postLobbyUpdate();
        return true;
    }

    // Added add spectator method.
    public boolean addSpectator(Player spectator)
    {
        if(state == GameState.OVER)
        {
            return false;
        }
        spectators.add(spectator);
        return true;
    }

    // Starts game only in waiting state.
    public void startGame()
    {
        if(state == GameState.WAITING)
        {
            state = GameState.IN_ROUND;
            startNextRound();
        }
    }

    // Increments round.
    public void startNextRound()
    {
        roundCount++;
        state=GameState.IN_ROUND;
        postMessage("ROUND_START|");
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
