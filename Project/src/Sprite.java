import java.awt.geom.Point2D;
import java.util.List;
import java.util.Map;

public enum Sprite {

    // EVERYTHING BELOW IS SCALED OFF BACKGROUND IMAGE TAKING FULL WINDOW.
    // Needs to be resized.
    SQUIRREL(1,"Squirrel", "images/sprites/squirrel.png",110,80,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(570,510),    // Left side of tree trunk.
                            new Point2D.Double(660,480),    //Right side of tree trunk.
                            new Point2D.Double(490,300),    // On left branch.
                            new Point2D.Double(800,260),    // On right branch.
                            new Point2D.Double(420,560)     // On dirt path.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),
    BIRD(2,"Bird", "images/sprites/Bird.png",110,75,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(120,80),    // Left sky
                            new Point2D.Double(1150,75),   // Far right sky.
                            new Point2D.Double(280,160),   // Between left mountain and sky.
                            new Point2D.Double(950,140)   // Between right mountain and sky.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),
    FROG(3,"frog", "images/sprites/frog.png",100,85,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(780,630),    // Grass besides stream.
                            new Point2D.Double(850,590),   // On rock stream
                            new Point2D.Double(920,610),   // Streams side.
                            new Point2D.Double(600,1620)   // Again by stream.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),
    BUTTERFLY(4,"Butterfly", "images/sprites/Butterfly.png",85,70,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(160,400),    // Left of grass mid air.
                            new Point2D.Double(310,360),   // above dirt path
                            new Point2D.Double(780,380),   // right of tree mid air.
                            new Point2D.Double(1050,420)   // far right mid air.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),
    FLOWER(5,"Flower", "images/sprites/flower.png",65,110,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(95,600),    // far left grass
                            new Point2D.Double(270,620),   // left grass mid.
                            new Point2D.Double(770,610),   // grass right of tree.
                            new Point2D.Double(420,640)   // dirt path.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),
    BEE(6,"Bee", "images/sprites/Bee.png",60,55,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(470,170),    // Left top of tree in leaves.
                            new Point2D.Double(760,155),   // Top of tree in leaves.
                            new Point2D.Double(290,310),   // mid air left of trunk.
                            new Point2D.Double(640,230)   // Right trunk mid air.
                    ),
                    // Not ready yet, this will be for lvl 2.
                    "F2.jpg",List.of()
            )
    ),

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

    private boolean claimed;


    Sprite(int ID, String displayName, String imagePath, double width, double height, Map<String, List<Point2D>> spawnPointsByMap) {
        this.ID = ID;
        this.displayName = displayName;
        this.imagePath = imagePath;
        this.width = width;
        this.height = height;
        this.hitboxRadius = setHitboxRadius();
        this.spawnPointsByMap = spawnPointsByMap;
        claimed = false;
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

    public void setClaimed(){
        claimed = true;
    }

    public double getHitBox() {
        return hitboxRadius;
    }

    public int getID() {
        return ID;
    }


}
