import java.awt.geom.Point2D;
import java.util.List;
import java.util.Map;

public enum Sprite {

    // EVERYTHING BELOW IS SCALED OFF BACKGROUND IMAGE TAKING FULL WINDOW.
    // Needs to be resized once created.
    SQUIRREL(1,"Squirrel", "images/sprites/squirrel.png",110,80,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(570,510),    // Left side of tree trunk.
                            new Point2D.Double(660,480),    //Right side of tree trunk.
                            new Point2D.Double(490,300),    // On left branch.
                            new Point2D.Double(800,260),    // On right branch.
                            new Point2D.Double(420,560)     // On dirt path.
                    ),
                    "F2.jpg",List.of(
                            new Point2D.Double(120,480),    // left tree(left of trunk).
                            new Point2D.Double(1150,460),   // right tree(right of trunk)
                            new Point2D.Double(200,560),   // base of left tree on rocks.
                            new Point2D.Double(1050,540)    // Base of right tree by rocks.
                    )
            )
    ),
    BIRD(2,"Bird", "images/sprites/Bird.png",110,75,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(120,80),    // Left sky
                            new Point2D.Double(1150,75),   // Far right sky.
                            new Point2D.Double(280,160),   // Between left mountain and sky.
                            new Point2D.Double(950,140)   // Between right mountain and sky.
                    ),
                    "F2.jpg",List.of(
                            new Point2D.Double(100,70),    // Sky far left
                            new Point2D.Double(1150,80),   // Sky far right.
                            new Point2D.Double(300,100),   // Above left pine trees.
                            new Point2D.Double(640,90)    // Above waterfall
                    )
            )
    ),
    FROG(3,"frog", "images/sprites/frog.png",100,85,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(780,630),    // Grass besides stream.
                            new Point2D.Double(850,590),   // On rock stream
                            new Point2D.Double(920,610),   // Streams side.
                            new Point2D.Double(600,1620)   // Again by stream.
                    ),
                    "F2.jpg",List.of(
                            new Point2D.Double(910,590),    // Pond edge center.
                            new Point2D.Double(920,610),   // stream rocks close left(on grass).
                            new Point2D.Double(780,630),   // Pond edge right.
                            new Point2D.Double(600,620)    // rocks right of pond.
                    )
            )
    ),
    BUTTERFLY(4,"Butterfly", "images/sprites/Butterfly.png",85,70,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(160,400),    // Left of grass mid air.
                            new Point2D.Double(310,360),   // above dirt path
                            new Point2D.Double(780,380),   // right of tree mid air.
                            new Point2D.Double(1050,420)   // far right mid air.
                    ),
                    "F2.jpg",List.of(
                            new Point2D.Double(180,420),    // mid air left of grass.
                            new Point2D.Double(350,500),   // above dirt path
                            new Point2D.Double(950,430),   // mid air right grass.
                            new Point2D.Double(1100,480)    // far right mid air.
                    )
            )
    ),
    FLOWER(5,"Flower", "images/sprites/flower.png",65,110,
            Map.of("F1.jpg", List.of(
                            new Point2D.Double(95,600),    // far left grass
                            new Point2D.Double(270,620),   // left grass mid.
                            new Point2D.Double(770,610),   // grass right of tree.
                            new Point2D.Double(420,640)   // dirt path.
                    ),
                    "F2.jpg",List.of(
                            new Point2D.Double(170,590),    // left of grass near flowers.
                            new Point2D.Double(280,610),   // dirt path left edge.
                            new Point2D.Double(980,570),   // right grass near flowers.
                            new Point2D.Double(1080,600)    // far right grass.

                    )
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
                    "F2.jpg",List.of(
                            new Point2D.Double(500,150),    // Above waterfall top.
                            new Point2D.Double(350,200),   // mid air left trees.
                            new Point2D.Double(850,180),   // mid air right trees
                            new Point2D.Double(640,300)    // mid air center above pond.
                    )
            )
    ),

    // START OF OCEAN SPRITES.
    GOLDFISH(7,"Goldfish", "images/sprites/Goldfish.png",70,60,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(300,300),    // Middle of the water left of the ruins.
                            new Point2D.Double(640,250),    // mid water center.
                            new Point2D.Double(950,320),    // mid water right ruins
                            new Point2D.Double(450,400)     // Should be near coral(coral spawn)
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(200,300),    // left of shipwreck
                            new Point2D.Double(700,200),   // above shipwreck.
                            new Point2D.Double(1050,350),   // right of shipwreck.
                            new Point2D.Double(400,450)    // By anchor.
                    )
            )
    ),
    CLOWNFISH(8,"Clownfish", "images/sprites/Clownfish.png",75,65,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(180,350),    // near left coral.
                            new Point2D.Double(850,300),    // near right coral
                            new Point2D.Double(550,420),    // near center coral
                            new Point2D.Double(1050,400)     // right coral but farther more hidden pos.
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(150,400),     // near left coral.
                            new Point2D.Double(900,350),     // near right coral
                            new Point2D.Double(500,300),    // by shipwreck.
                            new Point2D.Double(1100,420)    // right coral but farther more hidden pos.
                    )
            )
    ),
    STARFISH(9,"Starfish", "images/sprites/Starfish.png",70,60,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(300,300),    // Middle of the water left of the ruins.
                            new Point2D.Double(640,250),    // mid water center.
                            new Point2D.Double(950,320),    // mid water right ruins
                            new Point2D.Double(450,400)     // Should be near coral(coral spawn)
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(200,300),    // left of shipwreck
                            new Point2D.Double(700,200),   // above shipwreck.
                            new Point2D.Double(1050,350),   // right of shipwreck.
                            new Point2D.Double(400,450)    // By anchor.
                    )
            )
    ),
    // SEAGULL not needed I made it an underwater theme.
    TREASURE_CHEST(10,"TreasureChest", "images/sprites/TreasureChest.png",100,90,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(250,640),    // To left on stone floor.
                            new Point2D.Double(600,660),    // center near steps.
                            new Point2D.Double(950,645)    // right side of the floor.
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(300,650),    // near barrel on the floor.
                            new Point2D.Double(650,660),   // center sea floor.
                            new Point2D.Double(850,645)    // near coral right.
                    )
            )
    ),
    TURTLE(11,"Turtle", "images/sprites/Turtle.png",90,80,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(350,280),    // More to the left.
                            new Point2D.Double(750,330),    // More to right.
                            new Point2D.Double(1000,288),    // center
                            new Point2D.Double(586,450)     // floor.
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(200,250),    // left from middle.
                            new Point2D.Double(600,300),   // near shipwreck.
                            new Point2D.Double(950,280),   // right from middle.
                            new Point2D.Double(400,400)    // By anchor.
                    )
            )
    ),
    SCUBADIVER(12,"ScubaDiver", "images/sprites/ScubaDiver.png",80,110,
            Map.of("O1.jpg", List.of(
                            new Point2D.Double(280,350),    // left ruins.
                            new Point2D.Double(640,300),    // center between ruins.
                            new Point2D.Double(950,380),    // right ruins.
                            new Point2D.Double(450,500)     // closer to floor might be center floor.
                    ),
                    "O2.jpg",List.of(
                            new Point2D.Double(300,320),    // near wreck.
                            new Point2D.Double(650,380),   // above shipwreck.
                            new Point2D.Double(950,380),   // right from center.
                            new Point2D.Double(234,450)    // close to anchor.
                    )
            )
    ),

    // S
    // For lvl 2 comments they are just in general direction.
    // All sprites have a good amount of spawn points so collisions shouldn't happen.
    ROCKETSHIP(13,"RocketShip", "images/sprites/RocketShip.png",80,120,
            Map.of("S1.jpg", List.of(
                            new Point2D.Double(150,200),    // TL
                            new Point2D.Double(1050,180),    // TR
                            new Point2D.Double(200,500),    // BL
                            new Point2D.Double(1000,520)     // BR
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(200,150),    // TL
                            new Point2D.Double(1000,200),   // TR
                            new Point2D.Double(300,500),   // BL
                            new Point2D.Double(900,550)    // BR
                    )
            )
    ),
    UFO(14,"Ufo", "images/sprites/Ufo.png",100,70,
            Map.of("S1.jpg", List.of(
                            // Closer to station spawns.
                            new Point2D.Double(250,150),    // L
                            new Point2D.Double(950,170),    // R
                            new Point2D.Double(180,400),    // L
                            new Point2D.Double(1050,420)     // R
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(200,150),    // TL
                            new Point2D.Double(1000,200),   // TR
                            new Point2D.Double(310,500),   // BL
                            new Point2D.Double(1000,500)    // BR
                    )
            )
    ),
    SHOOTING_STAR(15,"ShootingStar", "images/sprites/ShootingStar.png",110,50,
            Map.of("S1.jpg", List.of(

                            new Point2D.Double(200,80),    // TL
                            new Point2D.Double(600,60),    // TC
                            new Point2D.Double(1000,100),    // TL
                            new Point2D.Double(150,600)     // BL
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(150,70),    // TL
                            new Point2D.Double(550,50),   // TC
                            new Point2D.Double(1050,90),   // TR
                            new Point2D.Double(900,600)    // BR
                    )
            )
    ),
    BLUE_PLANET(16,"BluePlanet", "images/sprites/BluePlanet.png",100,100,
            Map.of("S1.jpg", List.of(

                            new Point2D.Double(120,150),    // TL
                            new Point2D.Double(1100,180),    // TR
                            new Point2D.Double(130,580),    // BL
                            new Point2D.Double(1080,560)     // BR
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(150,120),    // TL
                            new Point2D.Double(1050,150),   // TR
                            new Point2D.Double(120,600),   // BL
                            new Point2D.Double(1100,580)    // BR
                    )
            )
    ),
    GREEN_PLANET(17,"GreenPlanet", "images/sprites/GreenPlanet.png",100,100,
            Map.of("S1.jpg", List.of(

                            new Point2D.Double(150,120),    // TL
                            new Point2D.Double(1050,200),    // TR
                            new Point2D.Double(180,550),    // BL
                            new Point2D.Double(1000,570)     // BR
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(120,180),    // TL
                            new Point2D.Double(1080,120),   // TR
                            new Point2D.Double(150,560),   // BL
                            new Point2D.Double(1050,600)    // BR
                    )
            )
    ),
    YELLOW_PLANET(18,"YellowPlanet", "images/sprites/YellowPlanet.png",100,100,
            Map.of("S1.jpg", List.of(

                            new Point2D.Double(180,180),    // TL
                            new Point2D.Double(1000,150),    // TR
                            new Point2D.Double(150,520),    // BL
                            new Point2D.Double(1050,540)     // BR
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(200,130),    // TL
                            new Point2D.Double(1000,170),   // TR
                            new Point2D.Double(180,580),   // BL
                            new Point2D.Double(1020,560)    // BR
                    )
            )
    ),
    GALAXY(19,"Galaxy", "images/sprites/Galaxy.png",90,70,
            Map.of("S1.jpg", List.of(

                            new Point2D.Double(100,100),    // TL
                            new Point2D.Double(1150,80),    // TR
                            new Point2D.Double(100,620),    // BL
                            new Point2D.Double(1150,630)     // BR
                    ),
                    "S2.jpg",List.of(
                            new Point2D.Double(100,100),    // TL
                            new Point2D.Double(1150,80),   // TR
                            new Point2D.Double(100,620),   // BL
                            new Point2D.Double(1150,630)    // BR
                    )
            )
    ),

    // CITY SPRITES.
    RED_CAR(20,"RedCar", "images/sprites/RedCar.png",100,60,
            Map.of("C1.jpg", List.of(

                            new Point2D.Double(520,680),    // Close left
                            new Point2D.Double(680,680),    // close right
                            new Point2D.Double(560,560),    // mid left
                            new Point2D.Double(660,490)     // Far back.
                    ),
                    "C2.jpg",List.of(
                            new Point2D.Double(900,670),    // Close right
                            new Point2D.Double(980,580),   // on curving road.
                            new Point2D.Double(1050,490),   // up the main road.
                            new Point2D.Double(1100,420)    // Far road.
                    )
            )
    ),
    BLUE_CAR(21,"BlueCar", "images/sprites/BlueCar.png",100,60,
            Map.of("C1.jpg", List.of(

                            new Point2D.Double(580,660),    // Close left
                            new Point2D.Double(720,660),    // Close right.
                            new Point2D.Double(600,540),    // mid of road.
                            new Point2D.Double(640,470)     // far road.
                    ),
                    "C2.jpg",List.of(
                            new Point2D.Double(950,655),    // Close bottom of road.
                            new Point2D.Double(1010,570),   // Mid road.
                            new Point2D.Double(1070,480),   // Up road
                            new Point2D.Double(1130,410)    // near crosswalk.
                    )
            )
    ),
    BUS(22,"Bus", "images/sprites/Bus.png",130,65,
            Map.of("C1.jpg", List.of(

                            new Point2D.Double(610,670),    // Close center of road.
                            new Point2D.Double(625,555),    // mid of road.
                            new Point2D.Double(635,555)    // Far road small.
                            //new Point2D.Double(1150,630)     // BR
                    ),
                    "C2.jpg",List.of(
                            new Point2D.Double(970,660),    // Close road bottom.
                            new Point2D.Double(1020,550),   // Mid road
                            new Point2D.Double(1080,450)   // Far road.
                            //new Point2D.Double(1150,630)    // BR
                    )
            )
    ),
    PERSON_WALKING_1(23,"PersonWalking1", "images/sprites/PersonWalking1.png",45,90,
            Map.of("C1.jpg", List.of(

                            new Point2D.Double(140,600),    // close left side walk.
                            new Point2D.Double(220,560),    // mid left sidewalk.
                            new Point2D.Double(1000,595),    // Close right sidewalk
                            new Point2D.Double(920,555)     // Mid right sidewalk
                    ),
                    "C2.jpg",List.of(
                            new Point2D.Double(250,570),    // Park path close.
                            new Point2D.Double(450,490),   // Mid park path.
                            new Point2D.Double(620,430),   // Near flower bed.
                            new Point2D.Double(820,510)    // Sidewalk near road edge.
                    )
            )
    ),
    PERSON_WALKING_2(24,"PersonWalking2", "images/sprites/PersonWalking2.png",45,90,
            Map.of("C1.jpg", List.of(

                            new Point2D.Double(100,100),    // Close left sidewalk.
                            new Point2D.Double(1150,80),    // Mid left side walk
                            new Point2D.Double(100,620),    // close right sidewalk.
                            new Point2D.Double(1150,630)     // mid right sidewalk.
                    ),
                    "C2.jpg",List.of(
                            new Point2D.Double(320,560),    // Same as last Person 1.
                            new Point2D.Double(520,480),
                            new Point2D.Double(700,420),
                            new Point2D.Double(780,500)
                    )
            )
    ),
    ;


    private final int ID;
    private final String displayName;
    private final String imagePath;
    private final double hitboxRadius;
    private final double width;
    private final double height;
    private final Map<String, List<Point2D>> spawnPointsByMap;


    Sprite(int ID, String displayName, String imagePath, double width, double height, Map<String, List<Point2D>> spawnPointsByMap) {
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

    public String getDisplayName() {
        return displayName;
    }

    public String getImagePath() {
        return imagePath;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public List<Point2D> getSpawnPoints(String backgroundId) {
        return spawnPointsByMap.get(backgroundId);
    }
}
