
public enum BackgroundSide {
    LEFT,
    RIGHT;
    public BackgroundSide opposite() {
        return switch (this) {
            case LEFT -> RIGHT;
            case RIGHT -> LEFT;
        };
    }
}
