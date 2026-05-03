public class ActiveSprite
{
    private final Sprite sprite;
    private final double x;
    private final double y;
    private final int slotNumber;       //spriteSpawnKey.
    private boolean found;              // player already found sprite.
    private String foundByID;           // which player found sprite.

    public boolean isClaimed()
    {
        return found;
    }

    public String getClaimedID()
    {
        return foundByID;
    }

    public Sprite getSprite()
    {
        return sprite;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public int getSlotNumber()
    {
        return slotNumber;
    }

    public ActiveSprite(Sprite sprite, double x, double y, int slotNumber)
    {
        this.sprite = sprite;
        this.x =x;
        this.y =y;
        this.slotNumber =slotNumber;
        this.found = false;
        this. foundByID =null;
    }

    public Boolean containsClick(double xcord, double ycord) {
        double centerX = x + sprite.getWidth() / 2.0;
        double centerY = y + sprite.getHeight() / 2.0;

        double dx = xcord - centerX;
        double dy = ycord - centerY;

        double totalDistance = Math.sqrt((dx * dx) + (dy * dy));

        return totalDistance <= sprite.getHitBox();
    }

    public void claim(String playerID)
    {
        this.found = true;
        this.foundByID = playerID;
    }

    public SpriteSpawnKey getKey()
    {
        return new SpriteSpawnKey(sprite,slotNumber);
    }
}
