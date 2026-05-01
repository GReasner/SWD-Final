//import java.util.ArrayList;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//public class LobbyManager {
//
//    private final Map<String, GameRoom> gameRooms;
//    private final SyncedIncrement nextPlayerNumber;
//    private final SyncedIncrement nextRoomNumber;
//
//     public LobbyManager(){
//         // threadsafe hashmap from google/ geeks for geeks
//         this.gameRooms = new ConcurrentHashMap<>();
//         this.nextPlayerNumber = new SyncedIncrement();
//         this.nextRoomNumber = new SyncedIncrement();
//     }
//
//
//    public String getNextPlayerId() {
//        nextPlayerNumber.increment();
//        return "P" + nextPlayerNumber.getCount();
//    }
//
//    public String getNextRoomId() {
//        nextRoomNumber.increment();
//        return "R" + nextRoomNumber.getCount();
//    }
//
//    public void removeRoom(String roomId) {
//        gameRooms.remove(roomId);
//    }
//
//}
