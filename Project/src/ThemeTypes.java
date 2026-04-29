

public enum ThemeTypes {

    FOREST("Forest"),
    OCEAN("Ocean"),
    SPACE("Space"),
    CITY("City");
    private final String displayName;

    ThemeTypes(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}
