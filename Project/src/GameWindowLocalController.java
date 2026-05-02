import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;

import static com.sun.glass.ui.gtk.GtkApplication.display;

public class GameWindowLocalController implements Initializable {

    //Contains the private member variables for the gamePane, score, and timer which will all be modified within the controller
    @FXML
    private Pane gamePane;
    @FXML
    private Label score;
    @FXML
    private Label timer;
    @FXML
    private ListView<String> leaderboard;

    private int scoreValue = 0;
    private int timeValue = 60;
    private List<ActiveSprite> properSprites;

    //Used java docs for the class Timeline given by Oracle to present a time countdown in an efficient manner
    //https://docs.oracle.com/javase/8/javafx/api/javafx/animation/Timeline.html
    private Timeline timeline;

    //Initialize function is what is called when controller is first accessed for a fxml file, and will allow data
    // to be set as soon as local game is pressed. Java Docs given by Oracle is found below
    //https://docs.oracle.com/javase/8/javafx/api/javafx/fxml/Initializable.html
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        GameRoom localGame = new GameRoom(); //Creates new gameroom object
        localGame.generateRound(); // calls the generate round method which randomizes themes and grabs appropriate sprites
        properSprites = localGame.getActiveSprites(); //Gets proper list of sprites
        loadBackground(localGame.getBackgroundPath());
        loadSprites(properSprites);
        setUpLeaderboard();
        startTimer(); //Starts the timer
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
                    endGame();
                }

            }
        }));
        timeline.setCycleCount(timeline.INDEFINITE);
        timeline.play();
    }

    private void loadBackground(String imagePath){
        Image background = new Image(imagePath);
        ImageView imageView = new ImageView(background);
        imageView.setPreserveRatio(false);
        imageView.fitWidthProperty().bind(gamePane.widthProperty());
        imageView.fitHeightProperty().bind(gamePane.heightProperty());
        gamePane.getChildren().add(imageView);
    }

    private void loadSprites(List<ActiveSprite> properSprites){
        for(int i=0; i<properSprites.size(); i++){
            Image spriteImage = new Image(properSprites.get(i).getSprite().getImagePath());
            ImageView sprite = new ImageView(spriteImage);
            sprite.setFitHeight(properSprites.get(i).getSprite().getHeight());
            sprite.setFitWidth(properSprites.get(i).getSprite().getWidth());
            sprite.setX(properSprites.get(i).getX());
            sprite.setY(properSprites.get(i).getY());
            sprite.setOnMouseClicked(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent mouseEvent) {
                    scoreValue++;
                    score.setText("Score: " + scoreValue);
                    gamePane.getChildren().remove(sprite);
                }
            });
            gamePane.getChildren().add(sprite);
        }
    }

    private void endGame(){
        timer.setText("GAMEOVER");
        LeaderboardCalculator.newScore("Test", scoreValue);
    }

    private void setUpLeaderboard(){
        ArrayList<String> rankedScores = LeaderboardCalculator.rankScores(LeaderboardCalculator.readScores());
        ObservableList<String> leaderboardList = FXCollections.observableArrayList(
                rankedScores.get(0), rankedScores.get(1), rankedScores.get(2), rankedScores.get(3), rankedScores.get(4)
        );
        leaderboard.setItems(leaderboardList);
    }

}
