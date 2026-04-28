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


}
