import java.awt.*;

public class Player {

    private int ID;

    private String name;

    private Color color;

    private int score;

    private boolean isSpectator;


    public Player (int ID, String name, Color color, boolean spectator){
        this.ID = ID;
        this.name = name;
        this.color = color;
        this.isSpectator = spectator;
    }



    public int getID() {
        return ID;
    }

    private void setID(int newID){
        this.ID = newID;
    }

    public String getName() {
        return name;
    }

    private void setName(String newName){
        this.name = newName;
    }

    public int getScore(){
        return score;
    }

    private void setScore(int newScore){
        this.score = newScore;
    }

    private void addScore(int score){
        this.score += score;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean isSpectator() {
        return isSpectator;
    }

    public void setSpectator(boolean spectator) {
        isSpectator = spectator;
    }
}
