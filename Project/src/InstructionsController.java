import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.ImageCursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class InstructionsController {

    @FXML private AnchorPane rootPane;
    @FXML private ImageView instructionsImage;
    @FXML private Button backButton;
    @FXML private ImageView backButtonImage;

    // oracle help center screen object / google AI result suggestion
    Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

    double width = screenBounds.getWidth();
    double height = screenBounds.getHeight() - 100;

    public void initialize() {
        backButtonImage.setPreserveRatio(true);

        instructionsImage.setFitHeight(height);
        instructionsImage.setFitWidth(width);

        Image cursorImage = new Image(getClass().getResource("/images/cursor/magnifierCursor.png").toExternalForm());
        ImageCursor magnifierCursor = new ImageCursor(cursorImage, 16, 16);
        rootPane.setCursor(magnifierCursor);
    }

    @FXML
    private void backButtonPressed(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Menu.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, stage.getWidth(), stage.getHeight());
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            System.out.println("Cannot load menu");
        }
    }
}