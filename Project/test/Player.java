//import java.awt.*;
//
//public class Player {
//
//    private int ID;
//
//    private String name;
//
//    private Color color;
//
//    private int score;
//
//    private boolean isSpectator;
//
//    private final ClientHandler connection;
//
//
//    public Player (int ID, String name, Color color, boolean spectator, ClientHandler connection){
//        this.ID = ID;
//        this.name = name;
//        this.color = color;
//        this.isSpectator = spectator;
//        this.connection = connection;
//    }
//
//    public void send(String message) {
//        connection.send(message);
//    }
//
//    public int getID() {
//        return ID;
//    }
//
//    private void setID(int newID){
//        this.ID = newID;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    private void setName(String newName){
//        this.name = newName;
//    }
//
//    public int getScore(){
//        return score;
//    }
//
//    private void setScore(int newScore){
//        this.score = newScore;
//    }
//
//    private void addScore(int score){
//        this.score += score;
//    }
//
//    public Color getColor() {
//        return color;
//    }
//
//    public void setColor(Color color) {
//        this.color = color;
//    }
//
//    public boolean isSpectator() {
//        return isSpectator;
//    }
//
//    public void setSpectator(boolean spectator) {
//        isSpectator = spectator;
//    }
//}
