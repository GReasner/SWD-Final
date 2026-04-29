import java.awt.*;
import java.awt.geom.Point2D;
import java.util.List;
import java.util.Map;

public enum Sprites {

    SQUIRREL,
    BIRD,
    FROG,
    BUTTERFLY,
    FLOWER,
    BEE,

    GOLDFISH,
    CLOWNFISH,
    STARFISH,
    SEAGULL,
    TREASURE_CHEST,
    TURTLE,
    SCUBADIVER,


    ROCKETSHIP,
    UFO,
    SHOOTING_STAR,
    BLUE_PLANET,
    GREEN_PLANET,
    YELLOW_PLANET,
    VOYAGER,

    RED_CAR,
    BLUE_CAR,
    BUS,
    PERSON_WALKING_1,
    PERSON_WALKING_2,
    ;


    private final int ID;
    private final String displayName;
    private final String imagePath;
    private final double hitboxRadius;
    private final double width;
    private final double height;
    private final Map<String, List<Point2D>> spawnPointsByMap;


    Sprites(int ID, String displayName, String imagePath, double width, double height, Map<String, List<Point2D>> spawnPointsByMap) {
        this.ID = ID;
        this.displayName = displayName;
        this.imagePath = imagePath;
        this.width = width;
        this.height = height;
        this.hitboxRadius = setHitboxRadius();
        this.spawnPointsByMap = spawnPointsByMap;
    }

    // dynamically set hit box circle based on longest side length
    public double setHitboxRadius(){
        if(this.height > this.width){
            return height;
        }
        else {
            return width;
        }
    }

    public double getHitBox() {
        return hitboxRadius;
    }

    public int getID() {
        return ID;
    }

}
