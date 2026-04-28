import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Scanner;

/**
 * Server class for the Painter application.
 *
 * This server:
 * - Listens for client connections
 * - Processes commands from the client
 * - Stores and retrieves drawing الملفات from disk
 *
 * Supported commands:
 * - "LIST" : returns available drawings
 * - "LOAD" : returns a specific drawing
 * - "SAVE" : saves a drawing to disk
 */
public class Server {

    private ObjectOutputStream output;
    private ObjectInputStream input;
    private ServerSocket server;
    private Socket connection;

    private static final int PORT = 12345;
    private static final String DRAWING_DIR = "server_drawings";

    /**
     * Constructs the PainterServer and ensures the drawing directory exists.
     */
    public Server() {
        File dir = new File(DRAWING_DIR);
        System.out.println("Saving drawings to: " + new File(DRAWING_DIR).getAbsolutePath());
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /**
     * Starts the server and continuously listens for incoming client connections.
     */
    public void runServer() {
        try {
            server = new ServerSocket(PORT);

            while (true) {
                try {
                    waitForConnection();
                    getStreams();
                    processConnection();
                } catch (EOFException eofException) {
                    System.out.println("Server terminated connection");
                } finally {
                    closeConnection();
                }
            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Waits for a client connection and establishes it.
     *
     * @throws IOException if an I/O error occurs while waiting
     */
    // wait for connection to arrive, then display connection info
    private void waitForConnection() throws IOException {
        System.out.println("Waiting for connection");
        connection = server.accept(); // allow server to accept connection
        System.out.println("Connection received from: " + connection.getInetAddress().getHostName());
    }

    /**
     * Initializes input and output streams for communication with the client.
     *
     * @throws IOException if stream setup fails
     */
    // get streams to send and receive data
    private void getStreams() throws IOException {
        // set up output stream for objects
        output = new ObjectOutputStream(connection.getOutputStream());
        output.flush(); // flush output buffer to send header information

        // set up input stream for objects
        input = new ObjectInputStream(connection.getInputStream());

        System.out.println("Got I/O streams");
    }

    /**
     * Reads a command from the client and delegates execution.
     *
     * @throws IOException if communication fails
     */
    // process connection with client
    private void processConnection() throws IOException {
        try {
            String command = (String) input.readObject();
            executeCommand(command);

        } catch (ClassNotFoundException classNotFoundException) {
            System.err.println("Unknown object type received");
        }
    }


    /**
     * Closes all active streams and the socket connection.
     */
    // close streams and socket
    private void closeConnection() {
        System.out.println("Terminating connection...");

        try {
            if (output != null) {
                output.close();
                output = null;
            }

            if (input != null) {
                input.close();
                input = null;
            }

            if (connection != null) {
                connection.close();
                connection = null;
            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Retrieves all saved drawing filenames from the server directory.
     *
     * @return a list of drawing file names
     */
    private ArrayList<String> getDrawingNames() {
        File folder = new File(DRAWING_DIR);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".jfxp"));

        ArrayList<String> names = new ArrayList<>();

        if (files != null) {
            Arrays.sort(files);

            for (File file : files) {
                names.add(file.getName());
            }
        }
        return names;
    }

    /**
     * Reads a drawing file and returns its contents as a list of strings.
     *
     * @param fileName the name of the file to read
     * @return list of serialized drawing data
     */
    private ArrayList<String> readDrawingFile(String fileName) {
        ArrayList<String> drawingData = new ArrayList<>();
        File file = new File(DRAWING_DIR, fileName);

        Scanner inputFile = null;

        try {
            inputFile = new Scanner(file);

            while (inputFile.hasNextLine()) {
                drawingData.add(inputFile.nextLine());
            }
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.err.println("Drawing file not found: " + fileName);
        }
        finally {
            if (inputFile != null) {
                inputFile.close();
            }
        }
        return drawingData;
    }

    /**
     * Sends an object to the connected client.
     *
     * @param message the object to send
     */
    private void sendData(Object message) {
        try {
            output.writeObject(message);
            output.flush();
        } catch (IOException ioException) {
            System.err.println("Error writing object");
        }
    }

    /**
     * Executes a command received from the client.
     *
     * @param command the command string ("LIST", "LOAD", or "SAVE")
     * @throws IOException if communication fails
     */
    private void executeCommand(String command) throws IOException {
        try {
            if (command.equals("LIST")) {
                sendData(getDrawingNames());
            } else if (command.equals("LOAD")) {
                String drawingName = (String) input.readObject();
                sendData(readDrawingFile(drawingName));
            }else if (command.equals("SAVE")) {
                String drawingName = (String) input.readObject();

                ArrayList<String> drawingData = (ArrayList<String>) input.readObject();

                writeDrawingFile(drawingName, drawingData);
            }
        }catch (ClassNotFoundException classNotFoundException) {
            System.err.println("Unknown object type received");
        }
    }

    /**
     * Writes drawing data to a file on the server.
     *
     * @param fileName the name of the file to save
     * @param drawingData the drawing data to write
     * @throws FileNotFoundException if the file cannot be created
     */
    private void writeDrawingFile(String fileName, ArrayList<String> drawingData)
            throws FileNotFoundException {
        if (!fileName.endsWith(".jfxp")) {
            fileName += ".jfxp";
        }

        File file = new File(DRAWING_DIR, fileName);
        Formatter writer = new Formatter(file);

        for (String line : drawingData) {
            writer.format("%s%n", line);
        }
        writer.close();
    }
}