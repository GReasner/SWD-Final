public class Player {

    private String ID;

    private String name;

    private String color;

    private int score;

    private boolean isSpectator;

    private final ClientHandler connection;

    private final String ipAddress;

    // 6 colors same for all players.
    private final static String[] Colors = {"BLUE", "RED", "YELLOW", "GREEN","ORANGE","PURPLE"};


    public Player (String ID, String name, boolean spectator, ClientHandler connection, String ipAddress){
        this.ID = ID;
        this.name = name;
        this.color = colorPicker(ID);
        this.isSpectator = spectator;
        this.connection = connection;
        this.ipAddress = ipAddress;

        // Added player score starts at zero.
        this.score = 0;
    }

    // Randomly assigns player a color, ensures players can have the right color.
    private String colorPicker(String ID)
    {
        int number = 1;

        try {
            number = Integer.parseInt(ID.replace("P", ""));
        } catch (NumberFormatException e) {
            number = 1;
        }

        return Colors[(number - 1) % Colors.length];
    }

    public void send(String message) {
        connection.send(message);
    }

    public String getID() {
        return ID;
    }

    private void setID(int newID){
        this.ID = String.valueOf(newID);
    }

    public String getName() {
        return name;
    }

    private void setName(String newName){
        this.name = newName;
    }

    public int getScore(){
        return score;
    }

    protected void setScore(int newScore){
        this.score = newScore;
    }

    // Changed to public so game room can call.
    public void addScore(int score){
        this.score += score;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isSpectator() {
        return isSpectator;
    }

    public void setSpectator(boolean spectator) {
        isSpectator = spectator;
    }

    public String getIpAddress() {
        return ipAddress;
    }
}
