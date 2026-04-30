import java.awt.geom.Point2D;

public class ActiveSprite {
    private final Sprite sprite;
    private final int spawnNumber;
    private final Point2D position;
    private final BackgroundSide side;

    private boolean claimed;
    private String claimedByPlayerId;

    public ActiveSprite(Sprite sprite, int slotNumber, Point2D position, BackgroundSide side) {
        this.sprite = sprite;
        this.spawnNumber = slotNumber;
        this.position = position;
        this.side = side;
        this.claimed = false;
        this.claimedByPlayerId = null;
    }
    public SpriteSpawnKey getKey() {
        return new SpriteSpawnKey(sprite, spawnNumber);
    }

    public void claim(String playerId) {
        this.claimed = true;
        this.claimedByPlayerId = playerId;
    }

    public boolean containsClick(double x, double y) {
        return position.distance(x, y) <= sprite.getHitBox();
    }

    public Sprite getSprite() {
        return sprite;
    }

    public int getSpawnNumber() {
        return spawnNumber;
    }

    public Point2D getPosition() {
        return position;
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public boolean isClaimed() {
        return claimed;
    }

    public String getClaimedByPlayerId() {
        return claimedByPlayerId;
    }

    public BackgroundSide getSide() {
        return side;
    }
}

