import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LobbyManager {

    private final Map<String, GameRoom> gameRooms;
    private final SyncedIncrement nextPlayerNumber;
    private final SyncedIncrement nextRoomNumber;

     public LobbyManager(){
         // threadsafe hashmap from google/ geeks for geeks
         this.gameRooms = new ConcurrentHashMap<>();
         this.nextPlayerNumber = new SyncedIncrement();
         this.nextRoomNumber = new SyncedIncrement();
     }

    public GameRoom createRoom(Player leader) {
        String roomId = getNextRoomId();
        GameRoom room = new GameRoom(roomId, leader, this);
        room.addPlayer(leader);
        gameRooms.put(roomId, room);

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

        for (GameRoom room : gameRooms.values()) {
            builder.append(room.getRoomID()).append(",");
            builder.append(room.getPlayerCount()).append(",");
            builder.append(room.getSpectatorCount()).append(",");
            builder.append(room.getRoundCount()).append(",");
            builder.append(room.getState()).append(";");
        }

        return builder.toString();
    }

    public List<GameRoom> getRooms() {
        return new ArrayList<>(gameRooms.values());
    }

}
