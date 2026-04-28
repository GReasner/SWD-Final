import java.awt.*;
import java.util.ArrayList;
import java.util.Map;

public class GameSprites {

    private int ID;

    private double hitBox;

    private ArrayList<Point> spawnCoordinates;

    private Map<String, ArrayList<Point>> spawns;


    public GameSprites(double radius){

        this.hitBox = radius;
    }


    public double getHitBox() {
        return hitBox;
    }

    public void setHitBox(double size) {
        this.hitBox = size;
    }
}
