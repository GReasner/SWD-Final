import java.awt.geom.Point2D;

public class ActiveSprite {
    private final Sprite sprite;
    private final int slotNumber;
    private final Point2D position;

    private boolean claimed;
    private String claimedByPlayerId;

    public ActiveSprite(Sprite sprite, int slotNumber, Point2D position) {
        this.sprite = sprite;
        this.slotNumber = slotNumber;
        this.position = position;
    }
}

