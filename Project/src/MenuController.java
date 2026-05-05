import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javafx.scene.control.TextInputDialog;
import java.util.Optional;

import javafx.event.ActionEvent;

import java.io.IOException;
import java.net.Socket;

import javafx.scene.Cursor;
import javafx.scene.ImageCursor;
import javafx.scene.image.Image;

public class MenuController {

    @FXML
    private AnchorPane rootPane;

    @FXML
    private ImageView onlineImg;

    @FXML
    private ImageView localImg;

    @FXML
    private ImageView instructionsImg;

    @FXML
    private Button onlinePlayButton;
    @FXML
    private Button localPlayButton;
    @FXML
    private Button howToPlayButton;

    private ImageCursor magnifierCursor;


    public void initialize(){
        onlineImg.fitWidthProperty().bind(rootPane.widthProperty().multiply(0.2));
        localImg.fitWidthProperty().bind(rootPane.widthProperty().multiply(0.2));
        instructionsImg.fitWidthProperty().bind(rootPane.widthProperty().multiply(0.2));

        //set preservation ration found on "image view" oracle help and tutorialsPoint
        onlineImg.setPreserveRatio(true);
        localImg.setPreserveRatio(true);
        instructionsImg.setPreserveRatio(true);


        Image cursorImage = new Image(getClass().getResource("/images/cursor/magnifierCursor.png").toExternalForm());
        magnifierCursor = new ImageCursor(cursorImage, 16, 16);

        onlineImg.setOnMouseEntered(e -> rootPane.setCursor(magnifierCursor));
        onlineImg.setOnMouseExited(e -> rootPane.setCursor(Cursor.DEFAULT));

        localImg.setOnMouseEntered(e -> rootPane.setCursor(magnifierCursor));
        localImg.setOnMouseExited(e -> rootPane.setCursor(Cursor.DEFAULT));

        instructionsImg.setOnMouseEntered(e -> rootPane.setCursor(magnifierCursor));
        instructionsImg.setOnMouseExited(e -> rootPane.setCursor(Cursor.DEFAULT));
    }

    // Handles the instruction button being pressed
    @FXML
    private void instructionsButtonPressed(ActionEvent event) {
        try {
            switchScene("Instructions.fxml", event);
        } catch (Exception e) {
            System.out.println("Cannot load instruction fxml file");
        }
    }

    //Handles the action of clicking the online button, calling the fxml file for the online window
    @FXML
    private void onlineButtonPressed(ActionEvent event) {
        if (!canConnectToServer("18.118.143.49", 23615)) {
            displayError("Connection Error", "Failed to connect.");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Online Game");
        dialog.setHeaderText("Enter your player name");
        dialog.setContentText("Name:");

        Optional<String> result = dialog.showAndWait();



        if (!result.isPresent() || result.get().trim().isEmpty()) {
            return; // stays on menu
        }

        String name = result.get().trim();
        name = name.replace("|", "").replaceAll("\\s+", "_");

        if (name.length() > 16) {
            name = name.substring(0, 16);
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("GameWindowOnline.fxml"));
            Parent root = loader.load();

            GameWindowOnlineController controller = loader.getController();
            controller.setPlayerName(name);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, stage.getWidth(), stage.getHeight());
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean canConnectToServer(String host, int port) {
        try (Socket testSocket = new Socket(host, port)) {
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Displays an error message to the user.
     *
     * @param title the title of the error popup
     * @param messageToDisplay the message content
     */
    public void displayError(String title, String messageToDisplay) {
        Alert infoPopup = new Alert(Alert.AlertType.ERROR);
        infoPopup.setTitle(title);
        infoPopup.setContentText(messageToDisplay);

        infoPopup.showAndWait();
    }

    //Handles the action of clicking the local play button, calling the fxml file for the local window
    @FXML
    private void localButtonPressed(ActionEvent event) {
        try {
            switchScene("GameWindowLocal.fxml", event);
        } catch (Exception e) {
           e.printStackTrace();
        }
    }

    //Function called within all three buttons that handles opening a new fxml file by switching the scene that is displayed
    private void switchScene(String fxmlFile, ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root, stage.getWidth(), stage.getHeight());
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}
