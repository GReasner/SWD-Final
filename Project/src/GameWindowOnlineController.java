/** The Controller for the game window for online use*/
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.ImageCursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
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
import java.security.SecureRandom;
import java.util.Optional;
import java.util.*;
import java.util.concurrent.*;

import javafx.stage.Stage;
import javafx.util.*;

import javafx.scene.layout.VBox;

import javafx.animation.*;
//Implements initializable to run personalized code when fxml is first called
public class GameWindowOnlineController implements Initializable {

    @FXML
    private TextArea gameChat;
    @FXML
    private Pane gamePane;
    @FXML
    private Pane leftPane;
    @FXML
    private Pane rightPane;
    @FXML
    private Label rightLabel;
    @FXML
    private Label leftLabel;
    @FXML
    private Label score;
    @FXML
    private Label timer;
    @FXML
    private ListView<String> leaderboard;
    @FXML
    private HBox playerColor;

    @FXML private Pane roomBrowserPane;
    @FXML private VBox roomCard1;
    @FXML private VBox roomCard2;
    @FXML private VBox roomCard3;
    @FXML private VBox roomCard4;
    @FXML private VBox roomCard5;

    @FXML private Label roomTitle1;
    @FXML private Label roomTitle2;
    @FXML private Label roomTitle3;
    @FXML private Label roomTitle4;
    @FXML private Label roomTitle5;

    @FXML private Label roomState1;
    @FXML private Label roomState2;
    @FXML private Label roomState3;
    @FXML private Label roomState4;
    @FXML private Label roomState5;

    @FXML private Label roomStats1;
    @FXML private Label roomStats2;
    @FXML private Label roomStats3;
    @FXML private Label roomStats4;
    @FXML private Label roomStats5;

    @FXML private Button refreshRoomsButton;
    @FXML private Button startGameButton;
    @FXML private Button leaveRoomButton;

    @FXML private HBox gameHBox;
    @FXML private VBox gameCardVBox;

    @FXML private BorderPane rootPane;
    @FXML private HBox topBar;

    @FXML private TextField chatInput;


    private int scoreValue = 0;
    private int timeValue = 60;

    private Timeline roomRefreshTimer;

    private boolean isLeader = false;
    private boolean isInRoom = false;
    private int currentPlayerCount = 0;

    private String playerName;


    //Server functionality private member variables
    private Socket socket;
    private PrintWriter output;
    private BufferedReader input;
    private ExecutorService executor = Executors.newSingleThreadExecutor();


    private String serverPubIP = "18.118.143.49";
    private int UIowaAssignedPort = 23615;


    @FXML
    private void backButtonPressed(ActionEvent event){
        try {
            //remove from room
            if (isInRoom) {
                send("LEAVE_ROOM");
            }

            if (roomRefreshTimer != null) {
                roomRefreshTimer.stop();
            }
            // close connection
            if (socket != null) {
                socket.close();
            }

            // end thread
            executor.shutdownNow();

            // copy in from menucontroller switch scene, couldnt use directly b/c cant make static b/c getclass error
            Parent root = FXMLLoader.load(getClass().getResource("Menu.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
        }catch(Exception e){
            System.out.println("Cannot load menu");
        }
    }


    //Initialize function is what is called when controller is first accessed for a fxml file, and will allow data
    // to be set as soon as local game is pressed. Java Docs given by Oracle is found below
    //https://docs.oracle.com/javase/8/javafx/api/javafx/fxml/Initializable.html
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // public IP for AWS server is 18.118.143.49
        boolean connected = connectToServer(serverPubIP, UIowaAssignedPort);

        if (!connected) {
            displayError("Error", "Failed to connect.");


            return;
        }

        startListening();

        // make name assignment from menu thread safe to fixe null name bug
        Platform.runLater(() -> {
            if (playerName != null && !playerName.trim().isEmpty()) {
                send("SET_NAME|" + playerName);
            }
        });

        chatInput.setOnAction(e -> {
            String msg = chatInput.getText().trim();

            if (!msg.isEmpty()) {
                send("CHAT|" + msg);
                chatInput.clear();
            }
        });

        // set special cursor icon
        // suggested from google AI result - source from oracle help center under image cursor scene object
        Image cursorImage = new Image(getClass().getResource("/images/cursor/magnifierCursor.png").toExternalForm());
        ImageCursor magnifierCursor = new ImageCursor(cursorImage, 16, 16);

        rootPane.setCursor(magnifierCursor);

        //size scene to fit window
        roomBrowserPane.prefWidthProperty().bind(rootPane.widthProperty());
        roomBrowserPane.prefHeightProperty().bind(rootPane.heightProperty());

        topBar.prefWidthProperty().bind(rootPane.widthProperty());

        timer.maxWidthProperty().bind(topBar.widthProperty().multiply(0.5));
        score.maxWidthProperty().bind(topBar.widthProperty().multiply(0.5));

        gameHBox.prefWidthProperty().bind(gamePane.widthProperty());
        gameHBox.prefHeightProperty().bind(gamePane.heightProperty());

        gameCardVBox.layoutXProperty().bind(roomBrowserPane.widthProperty().multiply(0.05));
        gameCardVBox.layoutYProperty().bind(roomBrowserPane.heightProperty().multiply(0.05));

        gameCardVBox.prefWidthProperty().bind(roomBrowserPane.widthProperty().multiply(0.9));
        gameCardVBox.prefHeightProperty().bind(roomBrowserPane.heightProperty().multiply(0.9));

        roomCard1.prefWidthProperty().bind(gameCardVBox.widthProperty());
        roomCard2.prefWidthProperty().bind(gameCardVBox.widthProperty());
        roomCard3.prefWidthProperty().bind(gameCardVBox.widthProperty());
        roomCard4.prefWidthProperty().bind(gameCardVBox.widthProperty());
        roomCard5.prefWidthProperty().bind(gameCardVBox.widthProperty());

        roomCard1.prefHeightProperty().bind(gameCardVBox.heightProperty().multiply(0.1));
        roomCard2.prefHeightProperty().bind(gameCardVBox.heightProperty().multiply(0.1));
        roomCard3.prefHeightProperty().bind(gameCardVBox.heightProperty().multiply(0.1));
        roomCard4.prefHeightProperty().bind(gameCardVBox.heightProperty().multiply(0.1));
        roomCard5.prefHeightProperty().bind(gameCardVBox.heightProperty().multiply(0.1));

        leftPane.prefWidthProperty().bind(gameHBox.widthProperty().multiply(0.5));
        rightPane.prefWidthProperty().bind(gameHBox.widthProperty().multiply(0.5));

        leftPane.prefHeightProperty().bind(gameHBox.heightProperty());
        rightPane.prefHeightProperty().bind(gameHBox.heightProperty());


        // in game scene waits until needed
        gamePane.setVisible(false);
        gamePane.setManaged(false);
        gamePane.setMouseTransparent(true);

        score.setVisible(false);
        score.setManaged(false);

        timer.setManaged(false);
        timer.setVisible(false);

        roomBrowserPane.setVisible(true);
        roomBrowserPane.setManaged(true);


        // init buttons
        refreshRoomsButton.setOnAction(e -> send("GET_ROOMS"));

        startGameButton.setDisable(true);

        leaveRoomButton.setDisable(true);

        leaveRoomButton.setOnAction(e -> {
            if (isInRoom) {
                send("LEAVE_ROOM");
            }
        });

        startGameButton.setOnAction(e -> {
            if (isLeader && currentPlayerCount >= 2) {
                send("START_GAME");
            } else {
                gameChat.appendText("Need at least 2 players and leader status to start.\n");
            }
        });

        setupRoomCards();

        refreshRoomsButton.setOnAction(e -> send("GET_ROOMS"));

        roomRefreshTimer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> send("GET_ROOMS"))
        );
        roomRefreshTimer.setCycleCount(Animation.INDEFINITE);
        roomRefreshTimer.play();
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
                currentPlayerCount = countPlayers(parts[1]);
            } else {
                updatePlayers("");
                currentPlayerCount = 0;
            }

            if (isLeader && currentPlayerCount >= 2) {
                startGameButton.setDisable(false);
            } else {
                startGameButton.setDisable(true);
            }
        } else if (command.equals("SCORE_UPDATE")) {
            updateScoreLabel(parts[1]);

        } else if (command.equals("ROUND_START")) {
            roomBrowserPane.setVisible(false);
            roomBrowserPane.setManaged(false);

            score.setVisible(true);
            score.setManaged(true);

            timer.setManaged(true);
            timer.setVisible(true);

            gamePane.setVisible(true);
            gamePane.setManaged(true);
            gamePane.setMouseTransparent(false);

            gameChat.appendText("Round started\n");

            // clear old round
            leftPane.getChildren().clear();
            rightPane.getChildren().clear();

            // server sends background path
            if (parts.length > 6) {
                loadBackground(parts[6]);
            }

        }else if(command.equals("CURRENT_STATE")){
            loadBackground(parts[6]);

        } else if (command.equals("SPRITE_PLACEMENTS")) {
            //render sprites
            renderSprites(parts[1]);

        } else if (command.equals("DIFFERENCE_CLAIMED")) {
            // draw circles
            drawClaimedCircle(parts);

        } else if (command.equals("GAME_OVER")) {
            gameChat.appendText("\n======= GAME OVER =======\n");

            if (parts.length > 1) {
                gameChat.appendText("Final Leaderboard:\n");

                String[] lines = parts[1].split(";");

                for (String line : lines) {
                    line = line.trim();

                    if (!line.isEmpty()) {
                        gameChat.appendText(line + "\n");
                    }
                }
            } else {
                gameChat.appendText("No leaderboard received.\n");
            }

            gameChat.appendText("======================\n");

            leftPane.getChildren().clear();
            rightPane.getChildren().clear();

            gamePane.setVisible(false);
            gamePane.setManaged(false);
            gamePane.setMouseTransparent(true);

            roomBrowserPane.setVisible(true);
            roomBrowserPane.setManaged(true);

            isInRoom = false;
            isLeader = false;
            currentPlayerCount = 0;
            startGameButton.setDisable(true);

            send("GET_ROOMS");
            score.setVisible(true);
            score.setManaged(true);

            timer.setManaged(true);
            timer.setVisible(true);

        }else if (command.equals("ROOM_LIST")) {
            if (parts.length > 1) {
                updateRoomCards(parts[1]);
            } else {
                updateRoomCards("");
            }
        }else if (command.equals("ROOM_CREATED")) {
            isInRoom = true;
            isLeader = true;
            currentPlayerCount = 1;

            leaveRoomButton.setDisable(false);
            startGameButton.setDisable(true);

            gameChat.appendText("Created room. Waiting for another player...\n");

            send("GET_PLAYERS");
            send("GET_ROOMS");
        }
        else if (command.equals("JOINED_ROOM")) {
            isInRoom = true;
            isLeader = false;

            leaveRoomButton.setDisable(false);
            startGameButton.setDisable(true);

            gameChat.appendText("\nJoined room " + parts[1] + ".\n");

            send("GET_PLAYERS");
            send("GET_ROOMS");
        }else if (command.equals("LOBBY_UPDATE")) {
            send("GET_PLAYERS");
            send("GET_ROOMS");
        }else if (command.equals("SERVER_RESET")) {
            gameChat.appendText("Server reset: rooms cleared.\n");

            isInRoom = false;
            isLeader = false;
            currentPlayerCount = 0;

            startGameButton.setDisable(true);
            leaveRoomButton.setDisable(true);

            gamePane.setVisible(false);
            gamePane.setManaged(false);
            gamePane.setMouseTransparent(true);

            roomBrowserPane.setVisible(true);
            roomBrowserPane.setManaged(true);

            leftPane.getChildren().clear();
            rightPane.getChildren().clear();

            send("GET_ROOMS");
        }
        else if (command.equals("LEFT_ROOM")) {
            gameChat.appendText("\nLeft room.\n");

            isInRoom = false;
            isLeader = false;
            currentPlayerCount = 0;

            startGameButton.setDisable(true);
            leaveRoomButton.setDisable(true);

            gamePane.setVisible(false);
            gamePane.setManaged(false);
            gamePane.setMouseTransparent(true);

            roomBrowserPane.setVisible(true);
            roomBrowserPane.setManaged(true);

            leftPane.getChildren().clear();
            rightPane.getChildren().clear();

            send("GET_ROOMS");
        }
        else if (command.equals("ROOM_UPDATE")) {
            if (parts.length > 1) {
                gameChat.appendText(parts[1] + "\n");
            }
        }

        //When player object is stored on server, when game start happens the respective color of each player is sent
        // and this handles setting the background
        else if (command.equals("BACKGROUND_COLOR")){
            playerColor.setStyle("-fx-background-color: " + parts[1] + ";");
        }
    }

    private int countPlayers(String playerData) {
        if (playerData == null) return 0;
        if (playerData.isEmpty()) return 0;

        String[] players = playerData.split(";");
        int count = 0;

        for (String p : players) {
            if (!p.isEmpty()) {
                count++;
            }
        }

        return count;
    }

    private void setupRoomCards() {
        setOffline(1);
        setOffline(2);
        setOffline(3);
        setOffline(4);
        setOffline(5);
    }

    private void updateRoomCards(String roomData) {

        setOffline(1);
        setOffline(2);
        setOffline(3);
        setOffline(4);
        setOffline(5);

        if (roomData == null) return;
        if (roomData.isEmpty()) return;

        String[] rooms = roomData.split(";");

        for (int i = 0; i < rooms.length && i < 5; i++) {

            if (rooms[i].isEmpty()) continue;

            String[] f = rooms[i].split(",");

            String id = "";
            String state = "LOBBY";
            String players = "0";
            String spectators = "0";
            String round = "-";
            String time = "-";

            if (f.length > 0) id = f[0];
            if (f.length > 1) players = f[1];
            if (f.length > 2) spectators = f[2];
            if (f.length > 3) round = f[3];
            if (f.length > 4) state = f[4];
            if (f.length > 5) time = f[5];

            setOnline(i + 1, id, state, players, spectators, round, time);
        }
    }

    private void setOffline(int slot) {
        getTitle(slot).setText("SERVER " + slot);
        getState(slot).setText("OFFLINE");
        getStats(slot).setText("Click to start online game");

        getCard(slot).setOnMouseClicked(e -> {
            if (!isInRoom) {
                send("CREATE_ROOM");
            } else {
                gameChat.appendText("You are already in a room.\n");
            }
        });
    }

    private void setOnline(int slot, String id, String state, String players, String spectators, String round, String time) {

        getTitle(slot).setText("SERVER " + id);
        getState(slot).setText("STATE: " + state);
        getStats(slot).setText("PLAYERS: " + players + "/5   SPECTATORS: " + spectators + "   ROUND: " + round + "/3   TIME: " + time);

        getCard(slot).setOnMouseClicked(e -> {
            if (!isInRoom) {
                send("JOIN_ROOM|" + id);
            } else {
                gameChat.appendText("You are already in a room.\n");
            }
        });
    }

    //get each game card
    private VBox getCard(int i) {
        if (i == 1) return roomCard1;
        if (i == 2) return roomCard2;
        if (i == 3) return roomCard3;
        if (i == 4) return roomCard4;
        return roomCard5;
    }

    // get titles on each game
    private Label getTitle(int i) {
        if (i == 1) return roomTitle1;
        if (i == 2) return roomTitle2;
        if (i == 3) return roomTitle3;
        if (i == 4) return roomTitle4;
        return roomTitle5;
    }

    //get live states
    private Label getState(int i) {
        if (i == 1) return roomState1;
        if (i == 2) return roomState2;
        if (i == 3) return roomState3;
        if (i == 4) return roomState4;
        return roomState5;
    }

    //get live stats
    private Label getStats(int i) {
        if (i == 1) return roomStats1;
        if (i == 2) return roomStats2;
        if (i == 3) return roomStats3;
        if (i == 4) return roomStats4;
        return roomStats5;
    }

    private void updatePlayers(String playerData) {

        if (playerData == null || playerData.isEmpty()) {
            gameChat.appendText("No players in room\n");
            return;
        }

        StringBuilder sb = new StringBuilder();
        // sb.append("\nPlayers:\n");

        String[] players = playerData.split(";");

        for (String player : players) {
            if (!player.isEmpty()) {

                String[] fields = player.split(",");

                if (fields.length >= 4) {
                    String playerName = fields[1];
                    String playerScore = fields[3];

                    sb.append(playerName)
                            .append(" - ")
                            .append(playerScore)
                            .append("\n");
                }
            }
        }

        gameChat.appendText(sb.toString());
    }


    //Timer object function must run on server so that it is shared by all users
    // Update time function which needs to be consistently called everytime "UPDATE_TIME|(integer value)" is received
    private void updateTime(String serverTime){
        String[] parsedServer = serverTime.split("\\|");
        int timerValue = Integer.valueOf(parsedServer[1]);
        timer.setText("Timer: " + timerValue);
    }

    private void loadBackground(String imgPath) {

        System.out.println("LB"+imgPath);
        System.out.println("str"+getClass().getResourceAsStream(imgPath));

        Image background = new Image(getClass().getResourceAsStream(imgPath));

        if (background.isError()) {
            background = new Image("file:" + imgPath);
        }

        ImageView leftBg = new ImageView(background);
        leftBg.setPreserveRatio(false);
        leftBg.fitWidthProperty().bind(leftPane.widthProperty());
        leftBg.fitHeightProperty().bind(leftPane.heightProperty());

        ImageView rightBg = new ImageView(background);
        rightBg.setPreserveRatio(false);
        rightBg.fitWidthProperty().bind(rightPane.widthProperty());
        rightBg.fitHeightProperty().bind(rightPane.heightProperty());

        leftPane.getChildren().add(0, leftBg);
        rightPane.getChildren().add(0, rightBg);
    }

    private void renderSprites(String sprite) {
        String[] sprites = sprite.split(";");

        for (String spriteData : sprites) {
            if (spriteData.isEmpty()) {
                continue;
            }

            String[] spriteParts = spriteData.split(",");

            String side = spriteParts[0];
            String imgPath = spriteParts[2];

            double x = Double.parseDouble(spriteParts[4]);
            double y = Double.parseDouble(spriteParts[5]);
            double width = Double.parseDouble(spriteParts[6]);
            double height = Double.parseDouble(spriteParts[7]);

            //Pane targetPane;

            Image img = new Image(getClass().getResourceAsStream(imgPath));

            if (img.isError()) {
                img = new Image("file:" + imgPath);
            }

            ImageView spriteView = new ImageView(img);
            spriteView.setFitWidth(width);
            spriteView.setFitHeight(height);

            double xRatio = x / 1280.0;
            double yRatio = y / 720.0;

            spriteView.layoutXProperty().bind(leftPane.widthProperty().multiply(xRatio));
            spriteView.layoutYProperty().bind(leftPane.heightProperty().multiply(yRatio));

            final String clickSide = side;
            final double clickX = x + width / 2.0;
            final double clickY = y + height / 2.0;

            spriteView.setOnMouseClicked(e -> send("CLICK|" + clickSide + "|" + clickX + "|" + clickY));

            leftPane.getChildren().add(spriteView);
        }
    }

    private void drawClaimedCircle(String[] parts) {
        String side = parts[1];

        double x = Double.parseDouble(parts[4]) + (Double.parseDouble(parts[4]) * .05);
        double y = Double.parseDouble(parts[5]) + (Double.parseDouble(parts[5]) * .05);
        String color = parts[7];

        Pane targetPane;

        if (side.equals("LEFT")) {
            targetPane = leftPane;
        } else {
            targetPane = rightPane;
        }

        Circle circle = new Circle();
        circle.setRadius(30);
        circle.setFill(Color.TRANSPARENT);
        circle.setStroke(Color.valueOf(color));
        circle.setStrokeWidth(3);

        double xRatio = x / 1280.0;
        double yRatio = y / 720.0;

        circle.centerXProperty().bind(leftPane.widthProperty().multiply(xRatio));
        circle.centerYProperty().bind(leftPane.heightProperty().multiply(yRatio));

        leftPane.getChildren().add(circle);
    }


    private void updateScoreLabel(String scoreData) {
        if (scoreData == null || scoreData.isEmpty()) {
            score.setText("Score: 0");
            return;
        }

        StringBuilder sb = new StringBuilder("Score: ");

        String[] players = scoreData.split(";");

        for (String player : players) {
            if (player.isEmpty()) continue;

            String[] fields = player.split(",");

            if (fields.length >= 3) {
                String name = fields[1];
                String playerScore = fields[2];

                sb.append(name)
                        .append(": ")
                        .append(playerScore)
                        .append("   ");
            }
        }

        score.setText(sb.toString());
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
}
