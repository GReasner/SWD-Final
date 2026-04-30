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

}
