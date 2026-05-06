import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LobbyManager {

    private final Map<String, GameRoom> gameRooms;
    private final SyncedIncrement nextPlayerNumber;
    private final SyncedIncrement nextRoomNumber;

    private long lastRoomResetTime;
    private static final long roomResetTime = 60 * 60 * 1000; // 30 minutes from ms


     public LobbyManager(){
         // threadsafe hashmap from google/ geeks for geeks
         this.gameRooms = new ConcurrentHashMap<>();
         this.nextPlayerNumber = new SyncedIncrement();
         this.nextRoomNumber = new SyncedIncrement();
         this.lastRoomResetTime = System.currentTimeMillis();
     }

    public GameRoom createRoom(Player leader) {
        checkForReset();

        String roomId = getNextRoomId();
        GameRoom room = new GameRoom(roomId, leader, this);
        room.addPlayer(leader);
        gameRooms.put(roomId, room);

        lastRoomResetTime = System.currentTimeMillis();

        return room;
    }

    public String getNextPlayerId() {
        nextPlayerNumber.increment();
        return "P" + nextPlayerNumber.getCount();
    }

    public String getNextRoomId() {
        nextRoomNumber.increment();
        return "R" + nextRoomNumber.getCount();
    }

    public GameRoom getRoom(String roomId) {
        return gameRooms.get(roomId);
    }

    public void removeRoom(String roomId) {
        gameRooms.remove(roomId);
    }

    public String getRoomListMessage() {
        StringBuilder builder = new StringBuilder();

        SyncedIncrement counter = new SyncedIncrement();
        int interval  = 30;
        for (GameRoom room : gameRooms.values()) {

            String time = "-";

            if (room.getState() == GameState.IN_ROUND) {
                time = String.valueOf(room.getTimeLeft());
            }

            builder.append(room.getRoomID()).append(",")
                    .append(room.getPlayerCount()).append(",")
                    .append(room.getSpectatorCount()).append(",")
                    .append(room.getRoundCount()).append(",")
                    .append(room.getState()).append(",")
                    .append(time)
                    .append(";");
        }

        // update server with rooms every 30 entries (~30 seconds)
        if (counter.getCount() >= 30 ) {
            System.out.println("ROOM_LIST|" + builder);
            counter.resetCount();
        }
        counter.increment();
        return builder.toString();
    }

    private void resetAllRooms() {
        for (GameRoom room : gameRooms.values()) {
            room.postMessage("SERVER_RESET|Rooms cleared due to timeout");

            // force players out cleanly
            for (Player player : new ArrayList<>(room.getPlayers())) {
                room.removePlayer(player);
            }
        }

        gameRooms.clear();

        System.out.println("All rooms reset due to timeout.");
    }

    private void checkForReset() {
        long now = System.currentTimeMillis();

        if (now - lastRoomResetTime >= roomResetTime) {
            resetAllRooms();
            lastRoomResetTime = now;
            nextRoomNumber.resetCount();
        }
    }

    public List<GameRoom> getRooms() {
        return new ArrayList<>(gameRooms.values());
    }

}
