import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javafx.event.ActionEvent;

public class MenuController {

    @FXML
    private ImageView backgroundImage;

    @FXML
    private AnchorPane rootPane;

    @FXML
    public void initialize() {
        backgroundImage.fitWidthProperty().bind(rootPane.widthProperty());
        backgroundImage.fitHeightProperty().bind(rootPane.heightProperty());
    }

    // Handles the instruction button being pressed
    @FXML
    private void instructionsButtonPressed(ActionEvent event){
        try{
        switchScene("Instructions.fxml", event);
        }catch(Exception e){
            System.out.println("Cannot load instruction fxml file");
        }
    }

    //Handles the action of clicking the online button, calling the fxml file for the online window
    @FXML
    private void onlineButtonPressed(ActionEvent event){
        try{
            switchScene("GameWindowOnline.fxml", event);
        } catch (Exception e) {
            System.out.println("Cannot load the online play fxml file");
        }
    }

    //Function called within all three buttons that handles opening a new fxml file by switching the scene that is displayed
    private void switchScene(String fxmlFile, ActionEvent event) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}