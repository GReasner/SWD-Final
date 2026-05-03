import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import javafx.event.ActionEvent;

import java.io.IOException;
import java.net.Socket;

public class MenuController {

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
        // public IP for AWS server is 18.118.143.49
        if (!canConnectToServer("18.118.143.49", 23615)) {
            displayError("Connection Error", "Failed to connect.");
            return;
        }

        try {
            switchScene("GameWindowOnline.fxml", event);
        } catch (Exception e) {
            System.out.println("Cannot load the online play fxml file");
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
