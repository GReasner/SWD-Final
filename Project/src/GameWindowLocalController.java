import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import java.util.ResourceBundle;

public class GameWindowLocalController implements Initializable {

    //Contains the private member variables for the gamePane, score, and timer which will all be modified within the controller
    @FXML
    private Pane gamePane;
    @FXML
    private Label score;
    @FXML
    private Label timer;

    private int scoreValue = 0;

    private int timeValue = 60;

    //Used java docs for the class Timeline given by Oracle to present a time countdown in an efficient manner
    //https://docs.oracle.com/javase/8/javafx/api/javafx/animation/Timeline.html
    private Timeline timeline;

    //Initialize function is what is called when controller is first accessed for a fxml file, and will allow data
    // to be set as soon as local game is pressed. Java Docs given by Oracle is found below
    //https://docs.oracle.com/javase/8/javafx/api/javafx/fxml/Initializable.html
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        randomizeBackground();
        startTimer();
    }

    //The randomizeBackgreund function first selects a random themeType.
    private void randomizeBackground(){
        //Stores all possible theme types
        ThemeType[] themeTypes = {ThemeType.OCEAN, ThemeType.FOREST, ThemeType.SPACE, ThemeType.CITY};
        //Randomly selects one of the themes
        ThemeType currentTheme = themeTypes[new Random().nextInt(4)];

    }

    //The timer function utilizes Timeline to countdown from 60 seconds, and then stops and will queue a gameover method
    //Methods were accessed also through Timelines oracle docs
    private void startTimer(){
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), new EventHandler<ActionEvent>(){
            public void handle(ActionEvent event){
                timeValue--;
                timer.setText("Timer: " + timeValue);

                if(timeValue == 0){
                    timeline.stop();
                }

            }
        }));
        timeline.setCycleCount(timeline.INDEFINITE);
        timeline.play();
    }
}
