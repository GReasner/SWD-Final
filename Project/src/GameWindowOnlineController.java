/** The Controller for the game window for online use*/
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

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

    private int scoreValue = 0;
    private int timeValue = 60;




    //Initialize function is what is called when controller is first accessed for a fxml file, and will allow data
    // to be set as soon as local game is pressed. Java Docs given by Oracle is found below
    //https://docs.oracle.com/javase/8/javafx/api/javafx/fxml/Initializable.html
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        try {
            Socket socket = new Socket("18.118.143.49", 23615);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Connected to server!");

            String firstMessage = input.readLine();
            System.out.println("Server says: " + firstMessage);

            output.println("GET_ROOMS");

            String secondMessage = input.readLine();
            System.out.println("Server says: " + secondMessage);

            output.println("SET_NAME|Grant");
            System.out.println(input.readLine());

            output.println("CREATE_ROOM");
            System.out.println(input.readLine());

            output.println("GET_ROOMS");
            System.out.println(input.readLine());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
