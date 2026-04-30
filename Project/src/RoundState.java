import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RoundState {

    private final List<ActiveSprite> leftSprites;
    private final List<ActiveSprite> rightSprites;

    // set to ensure uniqueness
    private final Set<SpriteSpawnKey> claimedDifferences;

    public RoundState(List<ActiveSprite> leftSprites, List<ActiveSprite> rightSprites) {
        this.leftSprites = leftSprites;
        this.rightSprites = rightSprites;
        this.claimedDifferences = new HashSet<>();
    }

    private ActiveSprite findClickedSprite(BackgroundSide side, double x, double y) {

        List<ActiveSprite> sprites;

        if (side == BackgroundSide.LEFT) {
            sprites = leftSprites;
        } else {
            sprites = rightSprites;
        }

        for (ActiveSprite sprite : sprites) {
            if (sprite.containsClick(x, y)) {
                return sprite;
            }
        }

        return null;
    }

    public List<ActiveSprite> getLeftSprites() {
        return leftSprites;
    }

    public List<ActiveSprite> getRightSprites() {
        return rightSprites;
    }
}
