import java.util.List;

public class ThemeLoader {

    public static Theme loadTheme(ThemeType type){
        return switch (type){
            case FOREST -> new Theme(ThemeType.FOREST, List.of(
                    new Background("F1.jpg", "/images/levels/forest/F1.jpg"),
                    new Background("F2.jpg", "/images/levels/forest/F2.jpg")),

                    // add appropriate sprites
                    List.of(Sprite.SQUIRREL, Sprite.BIRD, Sprite.FROG, Sprite.BUTTERFLY,
                            Sprite.FLOWER, Sprite.BEE
                    ));

            case OCEAN -> new Theme(ThemeType.OCEAN, List.of(
                    new Background("O1.jpg", "/images/levels/ocean/O1.jpg"),
                    new Background("O2.jpg", "/images/levels/ocean/O2.jpg")),

                    List.of(Sprite.GOLDFISH, Sprite.CLOWNFISH, Sprite.STARFISH, Sprite.STARFISH,
                            Sprite.TREASURE_CHEST, Sprite.TURTLE, Sprite.SCUBADIVER
                    ));

            case SPACE -> new Theme(ThemeType.SPACE,List.of(
                    new Background("S1.jpg", "/images/levels/space/S1.jpg"),
                    new Background("S2.jpg", "/images/levels/space/S2.jpg")),

                    List.of(Sprite.ROCKETSHIP, Sprite.UFO, Sprite.SHOOTING_STAR, Sprite.BLUE_PLANET,
                            Sprite.GREEN_PLANET, Sprite.YELLOW_PLANET, Sprite.GALAXY
                    ));

            case CITY -> new Theme(ThemeType.CITY,List.of(
                    new Background("C1.jpg", "/images/levels/city/C1.jpg"),
                    new Background("C2.jpg", "/images/levels/city/C2.jpg")),

                    List.of(Sprite.RED_CAR, Sprite.BLUE_CAR, Sprite.BUS, Sprite.PERSON_WALKING_1,
                            Sprite.PERSON_WALKING_2
                    ));
        };
    }
}

