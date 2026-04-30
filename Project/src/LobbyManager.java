import java.util.ArrayList;

public class LobbyManager {

    private ArrayList<GameRoom> gameRooms;


     public LobbyManager(){

     }

     public String listGames(){
        StringBuilder list = new StringBuilder("Games: \n");
         for (GameRoom gameRoom : gameRooms){
             list.append(gameRoom + "\n");
         }
         return String.valueOf(list);
     }

    private final SyncedIncrement nextPlayerNumber = new SyncedIncrement();

    public String getNextPlayerId() {
        nextPlayerNumber.increment();
        return "P" + nextPlayerNumber.getCount();
    }

    public void removeRoom(String roomId) {
        gameRooms.remove(roomId);
    }

}
