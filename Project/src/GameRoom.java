import java.util.List;
import java.util.concurrent.*;

public class GameRoom {

    private int roomID;
    private String theme;
    private int playerCount;
    private int spectatorCount;
    private int roundCount;
    private boolean inProgress; // still running or complete

    // CopyOnWriteArray from google search / stack overflow
    private final List<Player> players = new CopyOnWriteArrayList<>();
    private final List<Player> spectators = new CopyOnWriteArrayList<>();

    public GameRoom(){

    }

    public int getRoomID() {
        return roomID;
    }
    private void setRoomID(int newID){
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
