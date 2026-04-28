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
    TREASURECHEST,
    TURTLE,
    SCUBADIVER,


    ROCKETSHIP,
    UFO,
    SHOOTINGSTAR,
    BLUEPLANET,
    GREENPLANET,
    YELLOWPLANET,
    VOYAGER,

    REDCAR,
    BLUECAR,
    BUS,
    PERSONWALKING1,
    PERSONWALKING2,
    ;


    private final int ID;
    private final String displayName;
    private final String imagePath;
    private final double hitboxRadius;
    private final double width;
    private final double height;
    private final Map<String, List<Point2D>> spawnPointsByMap;


    Sprites(int ID, String displayName, String imagePath, double hitboxRadius, double width, double height, Map<String, List<Point2D>> spawnPointsByMap) {
        this.ID = ID;
        this.displayName = displayName;
        this.imagePath = imagePath;
        this.hitboxRadius = hitboxRadius;
        this.width = width;
        this.height = height;
        this.spawnPointsByMap = spawnPointsByMap;
    }
}
