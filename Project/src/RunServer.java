

public class RunServer {

    public static void main(String[] args) {

        int port = 23615;

        GameServer application = new GameServer(port);
        application.runServer();
    }
}
