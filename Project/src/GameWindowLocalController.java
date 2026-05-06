import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.ImageCursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.*;
import javafx.scene.ImageCursor;
import javafx.scene.image.Image;



public class GameWindowLocalController implements Initializable {

    //Contains the private member variables for the gamePane, score, and timer which will all be modified within the controller
    @FXML
    private Pane gamePane;
    @FXML
    private Pane leftPane;
    @FXML
    private Pane rightPane;
    @FXML
    private Label score;
    @FXML
    private Label timer;
    @FXML
    private ListView<String> leaderboard;
    @FXML
    private Label leftLabel;
    @FXML
    private Label rightLabel;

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

        Image cursorImage = new Image(getClass().getResource("/images/cursor/magnifierCursor.png").toExternalForm());
        ImageCursor magnifierCursor = new ImageCursor(cursorImage, 16, 16);

        leftPane.setCursor(magnifierCursor);
        rightPane.setCursor(magnifierCursor);


        GameRoom localGame = new GameRoom(); //Creates new gameroom object
        localGame.generateRound(); // calls the generate round method which randomizes themes and grabs appropriate sprites
        properSprites = localGame.getActiveSprites(); //Gets proper list of sprites
        loadBackground(localGame.getCurrentBackgroundPath());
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
                    Platform.runLater(new Runnable() {
                        public void run() {
                            endGame();
                        }
                });
                }

            }
        }));
        timeline.setCycleCount(timeline.INDEFINITE);
        timeline.play();
    }

    private void loadBackground(String imagePath){
        Image background = new Image(imagePath);

        ImageView leftBackground = new ImageView(background);
        leftBackground.setPreserveRatio(false);
        leftBackground.fitWidthProperty().bind(leftPane.widthProperty());
        leftBackground.fitHeightProperty().bind(leftPane.heightProperty());
        leftPane.getChildren().add(0,leftBackground);

        ImageView rightBackground = new ImageView(background);
        rightBackground.setPreserveRatio(false);
        rightBackground.fitWidthProperty().bind(rightPane.widthProperty());
        rightBackground.fitHeightProperty().bind(rightPane.heightProperty());
        rightPane.getChildren().add(0,rightBackground);

        /*

        ImageView imageView = new ImageView(background);
        imageView.setPreserveRatio(false);
        imageView.fitWidthProperty().bind(gamePane.widthProperty());
        imageView.fitHeightProperty().bind(gamePane.heightProperty());
        gamePane.getChildren().add(imageView);

         */
    }

    private void loadSprites(List<ActiveSprite> properSprites){
        for(int i=0; i<properSprites.size(); i++){
            Image spriteImage = new Image(properSprites.get(i).getSprite().getImagePath());
            ImageView sprite = new ImageView(spriteImage);
            sprite.setFitHeight(properSprites.get(i).getSprite().getHeight());
            sprite.setFitWidth(properSprites.get(i).getSprite().getWidth());

            // try to scale sprits by window.
            double windowX = properSprites.get(i).getX() / 1280.0;
            double windowY = properSprites.get(i).getY() / 720.0;

            sprite.layoutXProperty().bind(leftPane.widthProperty().multiply(windowX));
            sprite.layoutYProperty().bind(leftPane.heightProperty().multiply(windowY));

            /*
            sprite.setX(properSprites.get(i).getX());
            sprite.setY(properSprites.get(i).getY());
             */

            double spriteX = properSprites.get(i).getX();
            double spriteY = properSprites.get(i).getY();
            double centerX = (spriteX + properSprites.get(i).getSprite().getWidth() /2)/1280.0;
            double centerY = (spriteY + properSprites.get(i).getSprite().getHeight() /2)/745;

            sprite.setOnMouseClicked(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent mouseEvent) {
                    scoreValue++;
                    score.setText("Score: " + scoreValue);

                    // commented this out so circles can stay around sprites.
                    //gamePane.getChildren().remove(sprite);

                    // NEEDS TO BE TWEAKED.
                    Circle circle = new Circle();
                    circle.setRadius(50);
                    circle.setFill(Color.TRANSPARENT);
                    circle.setStroke(Color.RED);
                    circle.setStrokeWidth(3);
                    circle.centerXProperty().bind(leftPane.widthProperty().multiply(centerX));
                    circle.centerYProperty().bind(leftPane.heightProperty().multiply(centerY));

                    leftPane.getChildren().add(circle);

                    // MY CHANGE Just ends game once user finds all sprites.
                    if(scoreValue >= properSprites.size())
                    {
                        timeline.stop();
                        Platform.runLater(new Runnable() {
                            public void run() {
                                endGame();

                            }
                        });
                    }
                }
            });
            leftPane.getChildren().add(sprite);
        }
    }

    private void endGame(){
        timer.setText("GAMEOVER");

        TextInputDialog dialog = new TextInputDialog("ENTER NAME");
        dialog.setTitle("ENTER YOUR NAME");
        Optional<String> name = dialog.showAndWait();
        if (name.isPresent()){
            LeaderboardCalculator.newScore(name.get(), scoreValue);
        }
        else {
            LeaderboardCalculator.newScore("RandomPlayer", scoreValue);
        }
        returnToMainMenu();
    }

    private void setUpLeaderboard(){
        ArrayList<String> rankedScores = LeaderboardCalculator.rankScores(LeaderboardCalculator.readScores());
        ObservableList<String> leaderboardList = FXCollections.observableArrayList();
        for(int i =0; i < rankedScores.size(); i++){
            leaderboardList.add(rankedScores.get(i));
        }
        leaderboard.setItems(leaderboardList);
    }

    private void returnToMainMenu(){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Menu.fxml"));
            Stage stage = (Stage) timer.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
