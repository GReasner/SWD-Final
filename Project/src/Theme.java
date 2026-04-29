import java.util.List;

public class Theme {
    private final ThemeType type;
    private final List<String> backgroundFiles;

    public Theme(ThemeType type, List<String> backgroundFiles) {
        this.type = type;
        this.backgroundFiles = backgroundFiles;
    }
}
