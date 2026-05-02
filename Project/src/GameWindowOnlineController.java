/** The Controller for the game window for online use*/
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//Implements initializable to run personalized code when fxml is first called
public class GameWindowOnlineController implements Initializable {

    @FXML
    private TextArea gameChat;
    @FXML
    private Pane gamePane;
    @FXML
    private Label score;
    @FXML
    private Label timer;
    @FXML
    private ListView<String> leaderboard;
    @FXML
    private HBox playerColor;

    @FXML
    private TextField chatInput;

    private int scoreValue = 0;
    private int timeValue = 60;

    //Server functionality private member variables
    private Socket socket;
    private PrintWriter output;
    private BufferedReader input;
    private ExecutorService executor = Executors.newSingleThreadExecutor();




    //Initialize function is what is called when controller is first accessed for a fxml file, and will allow data
    // to be set as soon as local game is pressed. Java Docs given by Oracle is found below
    //https://docs.oracle.com/javase/8/javafx/api/javafx/fxml/Initializable.html
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // public IP for AWS server is 18.118.143.49
        boolean connected = connectToServer("18.118.143.49", 23615);

        if (!connected) {
            displayError("Error", "Failed to connect.");


            return;
        }

        startListening();

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Online Game");
        dialog.setHeaderText("Enter your player name");
        dialog.setContentText("Name:");

        Optional<String> result = dialog.showAndWait();

        if (result.isPresent() && !result.get().trim().isEmpty()) {
            send("SET_NAME|" + result.get().trim());
        } else {
            send("SET_NAME|Player");
        }

        chatInput.setOnAction(e -> {
            String msg = chatInput.getText().trim();

            if (!msg.isEmpty()) {
                send("CHAT|" + msg);
                chatInput.clear();
            }
        });
    }

    private void send(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    //Function that handles connecting to the online game server
    private boolean connectToServer(String host, int port) {
        try {
            socket = new Socket(host, port);
            output = new PrintWriter(socket.getOutputStream(), true);
            input  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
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


    //Function that handles listening to the server and pulling in data
    private void startListening() {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String line;
                    while ((line = input.readLine()) != null) {
                        final String msg = line;
                        Platform.runLater(new Runnable() {
                            public void run() {
                                onMessageReceived(msg);
                            }
                        });
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }


    //Parses through the commands and calls the respective function to handle them on the Client side
    private void onMessageReceived(String message){
            String[] parts = message.split("\\|");
            String command = parts[0];


        if (command.equals("TIMER")) {
            timer.setText("Timer: " + parts[1]);

        } else if (command.equals("CHAT")) {
            gameChat.appendText(parts[1] + ": " + parts[2] + "\n");

        } else if (command.equals("PLAYERS")) {
            if (parts.length > 1) {
                updatePlayers(parts[1]);
            } else {
                updatePlayers("");
            }

        } else if (command.equals("SCORE_UPDATE")) {
            score.setText("Score: " + parts[1]);

        } else if (command.equals("ROUND_START")) {
            gameChat.appendText("Round started\n");
            // background/sprite rendering
            gamePane.getChildren().clear();


        }else if(command.equals("CURRENT_STATE")){
            loadBackground(parts[6]);

        } else if (command.equals("SPRITE_PLACEMENTS")) {
            //render sprites
            renderSprites(parts[1]);

        } else if (command.equals("DIFFERENCE_CLAIMED")) {
            // draw circles
            drawClaimedCircle(parts);

        } else if (command.equals("GAME_OVER")) {
            gameChat.appendText("Game over\n");
        }


        //When player object is stored on server, when game start happens the respective color of each player is sent
        // and this handles setting the background
        else if (command.equals("BACKGROUND_COLOR")){
            playerColor.setStyle("-fx-background-color: " + parts[1] + ";");
        }
    }

    private void updatePlayers(String playerData) {
        leaderboard.getItems().clear();

        if (!playerData.isEmpty()) {


            String[] players = playerData.split(";");

            for (String player : players) {
                if (!player.isEmpty()) {

                    String[] fields = player.split(",");

                    if (fields.length >= 4) {
                        String playerID = fields[0];
                        String playerName = fields[1];
                        String playerColor = fields[2];
                        String playerScore = fields[3];
                        leaderboard.getItems().add(playerName + " (" + playerColor + ") - " + playerScore);
                    }
                }
            }
        }
    }


    //Timer object function must run on server so that it is shared by all users
    // Update time function which needs to be consistently called everytime "UPDATE_TIME|(integer value)" is received
    private void updateTime(String serverTime){
        String[] parsedServer = serverTime.split("\\|");
        int timerValue = Integer.valueOf(parsedServer[1]);
        timer.setText("Timer: " + timerValue);
    }

    private void loadBackground(String imgPath)
    {
        Image background = new Image(imgPath);
        ImageView imageView = new ImageView(background);
        imageView.setPreserveRatio(false);
        imageView.fitWidthProperty().bind(gamePane.widthProperty());
        imageView.fitHeightProperty().bind(gamePane.heightProperty());
        gamePane.getChildren().add(imageView);
    }

    private void renderSprites(String sprite)
    {
        String[] sprites = sprite.split(";");
        for(String spriteData : sprites)
        {
            String[] spriteParts = spriteData.split(",");

            String imgPath = spriteParts[2];
            double x = Double.parseDouble(spriteParts[4]);
            double y = Double.parseDouble(spriteParts[5]);
            double width = Double.parseDouble(spriteParts[6]);
            double height = Double.parseDouble(spriteParts[7]);

            Image img = new Image(imgPath);
            ImageView spriteView = new ImageView(img);
            spriteView.setFitWidth(width);
            spriteView.setFitHeight(height);

            // SCALING TO WINDOW, CAN DELETE OR CHANGE WINDOW DIMENSIONS.
            double xRatio = x/1280.0;
            double yRatio = y/720.0;
            spriteView.layoutYProperty().bind(gamePane.widthProperty().multiply(xRatio));
            spriteView.layoutYProperty().bind(gamePane.heightProperty().multiply(yRatio));

            spriteView.setOnMouseClicked(e -> send("CLICK|RIGHT|" + x + "|" + y));


            gamePane.getChildren().add(spriteView);

        }
    }

    private void drawClaimedCircle(String[] parts)
    {
        double x = Double.parseDouble(parts[4]);
        double y = Double.parseDouble(parts[5]);
        String color = parts[7];

        Circle circle = new Circle();
        circle.setRadius(30);
        circle.setFill(Color.TRANSPARENT);
        circle.setStroke(Color.valueOf(color));
        circle.setStrokeWidth(3);

        double xRatio = x/1280.0;
        double yRatio = y/720.0;
        circle.centerXProperty().bind(gamePane.widthProperty().multiply(xRatio));
        circle.centerYProperty().bind(gamePane.widthProperty().multiply(yRatio));

        gamePane.getChildren().add(circle);
    }




}
