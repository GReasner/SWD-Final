/** The Controller for the game window for online use*/
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.URL;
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
    public void initialize(URL url, ResourceBundle resourceBundle){
        connectToServer("localhost", 23615);
        startListening();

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
    private void connectToServer(String host, int port){
        try{
            socket = new Socket(host, port);
            output = new PrintWriter(socket.getOutputStream(), true);
            input  = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        }catch(IOException e){
            e.printStackTrace();
        }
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

        } else if (command.equals("SPRITE_PLACEMENTS")) {
            //render sprites

        } else if (command.equals("DIFFERENCE_CLAIMED")) {
            // draw circles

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




}
