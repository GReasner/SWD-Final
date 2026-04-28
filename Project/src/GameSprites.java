import java.awt.*;
import java.util.ArrayList;
import java.util.Map;

public class GameSprites {

    private int ID;

    private final double findRadius;

    private ArrayList<Point> spawnCoordinates;

    private Map<String, ArrayList<Point>> spawns;


    public GameSprites(double findRadius){

        this.findRadius = findRadius;
    }


}
