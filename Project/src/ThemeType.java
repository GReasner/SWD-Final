

public enum ThemeType {

    FOREST("Forest"),
    OCEAN("Ocean"),
    SPACE("Space"),
    CITY("City");
    private final String displayName;

    ThemeType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
