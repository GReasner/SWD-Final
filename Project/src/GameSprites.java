import java.awt.*;
import java.util.ArrayList;
import java.util.Map;

public class GameSprites {

    private int ID;

    private double foundRadius;

    private ArrayList<Point> spawnCoordinates;

    private Map<String, ArrayList<Point>> spawns;


    public GameSprites(double findRadius){

        this.foundRadius = findRadius;
    }


    public double getFoundRadius() {
        return foundRadius;
    }

    public void setFoundRadius(double foundRadius) {
        this.foundRadius = foundRadius;
    }
}
