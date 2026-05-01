import java.util.List;
import java.util.Random;

public class Theme {
    private final ThemeType type;
    private final List<Background> backgroundFiles;
    private final List<Sprite> sprites;


    public Theme(ThemeType type, List<Background> backgroundFiles, List<Sprite> sprites) {
        this.type = type;
        this.backgroundFiles = backgroundFiles;
        this.sprites = sprites;
    }

    public ThemeType getType() {
        return type;
    }

    public List<Background> getBackgroundFiles() {
        return backgroundFiles;
    }

    public List<Sprite> getSprites() {
        return sprites;
    }

    // Changed String to Background(obj), Supposed to return a background.
    public Background selectRandomBackground(){
        Random file = new Random();
        int fileCount = backgroundFiles.size();
        return backgroundFiles.get(file.nextInt(fileCount));
    }
}

