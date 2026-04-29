import java.awt.geom.Point2D;

public class SpawnSlot {
    private final Sprite sprite;
    private final int slotNumber;
    private final Point2D position;
    private final double hitboxRadius;

    public SpawnSlot(Sprite sprite, int slotNumber, Point2D position, double hitboxRadius) {
        this.sprite = sprite;
        this.slotNumber = slotNumber;
        this.position = position;
        this.hitboxRadius = hitboxRadius;
    }
}

