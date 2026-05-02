/** The Controller for the game window for online use*/
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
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


    private void onMessageReceived(String message){
            String[] parts = message.split("\\|");
            String command = parts[0];

            //If tree copied from ClientHandler class
        if (command.equals("CREATE_ROOM")) {


        } else if (command.equals("GET_ROOMS")) {


        } else if (command.equals("SPECTATE_ROOM")) {


        } else if (command.equals("JOIN_ROOM")) {


        } else if (command.equals("LEAVE_ROOM")){


        } else if (command.equals("START_GAME")) {


        } else if (command.equals("CLICK")) {

        }
        }


}
