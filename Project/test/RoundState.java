//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//
//public class RoundState {
//
//    private final List<ActiveSprite> leftSprites;
//    private final List<ActiveSprite> rightSprites;
//
//    // set to ensure uniqueness
//    private final Set<SpriteSpawnKey> claimedDifferences;
//
//    public RoundState(List<ActiveSprite> leftSprites, List<ActiveSprite> rightSprites) {
//        this.leftSprites = leftSprites;
//        this.rightSprites = rightSprites;
//        this.claimedDifferences = new HashSet<>();
//    }
//
//    public synchronized ClickResult validateClick(String playerId, BackgroundSide side, double x, double y) {
//        ActiveSprite clickedSprite = findClickedSprite(side, x, y);
//
//        if (clickedSprite == null) {
//            return ClickResult.miss();
//        }
//
//        SpriteSpawnKey key = clickedSprite.getKey();
//
//        if (claimedDifferences.contains(key)) {
//            return ClickResult.alreadyClaimed(clickedSprite);
//        }
//
//        boolean existsOnOppositeSide = existsOnSide(side.opposite(), key);
//
//        if (existsOnOppositeSide) {
//            return ClickResult.notDifferent(clickedSprite);
//        }
//
//        clickedSprite.claim(playerId);
//        claimedDifferences.add(key);
//
//        return ClickResult.correct(clickedSprite);
//    }
//
//    private ActiveSprite findClickedSprite(BackgroundSide side, double x, double y) {
//
//        List<ActiveSprite> sprites = getSpritesForSide(side);
//
//        for (ActiveSprite sprite : sprites) {
//            if (sprite.containsClick(x, y)) {
//                return sprite;
//            }
//        }
//
//        return null;
//    }
//
//    private boolean existsOnSide(BackgroundSide side, SpriteSpawnKey key) {
//
//        List<ActiveSprite> sprites = getSpritesForSide(side);
//
//        for (ActiveSprite sprite : sprites) {
//            if (sprite.getKey().equals(key)) {
//                return true;
//            }
//        }
//
//        return false;
//    }
//
//    private List<ActiveSprite> getSpritesForSide(BackgroundSide side) {
//        if (side == BackgroundSide.LEFT) {
//            return leftSprites;
//        } else {
//            return rightSprites;
//        }
//    }
//
//    public List<ActiveSprite> getLeftSprites() {
//        return leftSprites;
//    }
//
//    public List<ActiveSprite> getRightSprites() {
//        return rightSprites;
//    }
//}
