import java.awt.*;
import java.util.ArrayList;
import java.util.Map;

public class GameSprites {

    private int ID;

    private double hitBox;

    private ArrayList<Point> spawnCoordinates;

    private Map<String, ArrayList<Point>> spawns;


    public GameSprites(int ID, double radius){

        this.ID = ID;
        this.hitBox = radius;
    }


    public double getHitBox() {
        return hitBox;
    }

    public void setHitBox(double size) {
        this.hitBox = size;
    }

    public int getID() {
        return ID;
    }

    private void setID(int ID) {
        this.ID = ID;
    }
}
