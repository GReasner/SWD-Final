import java.awt.geom.Point2D;
import java.util.*;
import java.util.concurrent.*;

public class GameRoom {

    private String roomID;
    private String theme;
    private int playerCount;
    private int spectatorCount;
    private int roundCount;

    private ThemeType currentThemeType;
    private String currentBackgroundId;
    private String currentBackgroundPath;
    private RoundState currentRoundState;

    private final LobbyManager lobbyManager;
    private final Player leader;


    private GameState state;

    private final List<Player> players;
    private final List<Player> spectators;
    private final List<ActiveSprite> activeSprites;

    //timer from google search AI result
    private Timer roundTimer;
    private int timeLeft;

    private static final int totalRounds = 3;
    private static final int roundTime = 60000; // milliseconds for timer task
    private static final int maxPlayers = 5;

    public GameRoom(String roomID, Player leader, LobbyManager lobbyManager){
        this.roomID = roomID;
        this.lobbyManager = lobbyManager;
        this.leader = leader;

        // CopyOnWriteArray from google search / stack overflow
        this.players = new CopyOnWriteArrayList<>();
        this.spectators = new CopyOnWriteArrayList<>();

        this.activeSprites = new CopyOnWriteArrayList<>();


        this.state = GameState.WAITING;
        this.roundCount = 0;
    }

    //Default constructor that is used for local play
    public GameRoom(){
        this.activeSprites = new CopyOnWriteArrayList<>();
        this.players = new CopyOnWriteArrayList<>();
        this.spectators = new CopyOnWriteArrayList<>();

        this.lobbyManager = new LobbyManager();
        this.leader= null;

    }

    // Added add player method, only adds if game has not started.
    public boolean addPlayer(Player player) {
        if (state != GameState.WAITING) {
            return false;
        }

        if (players.size() >= maxPlayers) {
            return false;
        }

        player.setSpectator(false);
        players.add(player);
        postLobbyUpdate();

        return true;
    }

    // Added add spectator method.
    public boolean addSpectator(Player spectator) {
        if (state == GameState.OVER) {
            return false;
        }

        spectator.setSpectator(true);
        spectators.add(spectator);
        sendCurrentState(spectator);

        return true;
    }


    // Starts game only in waiting state.
    public void startGame(Player player)
    {if (!player.equals(leader)) {
        player.send("ERROR|Only leader can start");
        return;
    }

        if (players.size() < 2) {
            player.send("ERROR|Need at least 2 players");
            return;
        }

        if (state != GameState.WAITING) {
            player.send("ERROR|Game already started");
            return;
        }

        startNextRound();
    }

    public void generateRound() {
        currentThemeType = selectRandomTheme();

        Theme theme = ThemeLoader.loadTheme(currentThemeType);
        Background background = theme.selectRandomBackground();

        currentBackgroundId = background.id();
        currentBackgroundPath = background.path();

        List<ActiveSprite> leftSprites = new ArrayList<>();
        List<ActiveSprite> rightSprites = new ArrayList<>();

        Random random = new Random();

        // CHANGED
        List<Sprite> allSprites = new ArrayList<>(theme.getSprites());
        Collections.shuffle(allSprites);
        int spriteCount = 3 + random.nextInt(allSprites.size()-3+1);
        List<Sprite> selectedSprites = allSprites.subList(0,spriteCount);

        // CHANGED
        for (Sprite sprite : selectedSprites) {
            List<Point2D> spawnPoints = sprite.getSpawnPoints(currentBackgroundId);

            int spawnIndex = random.nextInt(spawnPoints.size());
            int spawnNumber = spawnIndex + 1;
            Point2D position = spawnPoints.get(spawnIndex);

            double x = position.getX();
            double y = position.getY();

            // reduce clipping
            int margin = 20;

            x = Math.max(margin, Math.min(x, 1280 - sprite.getWidth() - margin));
            y = Math.max(margin, Math.min(y, 720 - sprite.getHeight() - margin));

            ActiveSprite activeSprite = new ActiveSprite(sprite, x, y, spawnNumber);

            if (random.nextBoolean()) {
                leftSprites.add(activeSprite);
            } else {
                rightSprites.add(activeSprite);
            }
        }
        currentRoundState = new RoundState(leftSprites, rightSprites);
    }

    private ThemeType selectRandomTheme() {
        ThemeType[] themes = ThemeType.values();
        Random random = new Random();
        return themes[random.nextInt(themes.length)];
    }

    // Increments round.
    public void startNextRound() {
        cancelTimer();
        roundCount++;

        if (roundCount > totalRounds) {
            endGame();
            return;
        }

        generateRound();

        state = GameState.IN_ROUND;

        postMessage("ROUND_START|" + roundCount + "|" + totalRounds + "|" + roundTime + "|" + currentThemeType + "|"
                + currentBackgroundId + "|" + currentBackgroundPath + "|" + currentRoundState.getTotalDifferences());

        postMessage("SPRITE_PLACEMENTS|" + buildSpritePlacementMessage());
        postScoreUpdate();

        startTimer();


        System.out.println("Room " + roomID + " started round " + roundCount);
    }

    // timer task to end the round at time
    private void startTimer() {
        timeLeft = roundTime / 1000; // ms back to s

        postMessage("TIMER|" + timeLeft);

        roundTimer = new Timer();

        roundTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                timeLeft--;
                postMessage("TIMER|" + timeLeft);

                if (timeLeft <= 0) {
                    cancelTimer();
                    endRound();
                }
            }
            //wait 1 sec and repeat every sec
        }, 1000, 1000);
    }

    private void cancelTimer() {
        if (roundTimer != null) {
            roundTimer.cancel();
            roundTimer = null;
        }
    }

    // handles player click.
    public void handleClick(Player player, BackgroundSide side, double x, double y)
    {
        System.out.println("CLICK| player: " + player.getName() + " room=" + roomID + " side=" + side + " x=" + x + " y=" + y);

        if(state == GameState.IN_ROUND) {
            ClickResult result = currentRoundState.validateClick(player.getID(), side, x, y);

            System.out.println("RESULT| player: " + player.getName() + " room=" + roomID + " result=" + result.getResultType());

            if (result.isCorrect()) {

                ActiveSprite activeSprite = result.getActiveSprite();

                System.out.println("HIT| player: " + player.getName() + " sprite=" + activeSprite.getSprite().getID());

                player.addScore(1);

                postMessage("DIFFERENCE_CLAIMED|" + side + "|" + activeSprite.getSprite().getID() + "|" + activeSprite.getSlotNumber()
                        + "|" + activeSprite.getX() + "|" + activeSprite.getY() + "|" + player.getID() + "|" + player.getColor());

                postScoreUpdate();

                if (currentRoundState.allDifferencesClaimed()) {
                    endRound();
                }
            } else {
                System.out.println("MISS| player: " + player.getName());

                player.send("CLICK_RESULT|" + result.getResultType());
            }
        }
    }

    // Ends round or ends game.
    public void endRound() {
        cancelTimer();

        state = GameState.BETWEEN_ROUNDS;
        postMessage("ROUND_END|"+roundCount);

        System.out.println("Room " + roomID + " ended round " + roundCount);

        if (roundCount >= totalRounds) {
            endGame();
        } else {
            startNextRound();
        }
    }

    // End game.
    public void endGame() {
        cancelTimer();

        state = GameState.OVER;

        postMessage("GAME_OVER|" + buildLeaderboardMessage());

        for (Player player : players) {
            player.setScore(0);
        }

        players.clear();
        spectators.clear();

        lobbyManager.removeRoom(roomID);
        lobbyManager.getRoomListMessage();
    }

    // send state to passed player
    public void sendCurrentState(Player player) {
        player.send("CURRENT_STATE|" + state + "|" + roundCount + "|" + totalRounds + "|"
                + currentThemeType + "|" + currentBackgroundId + "|" + currentBackgroundPath);

        player.send("PLAYERS|" + getPlayersMessage());

        if (state == GameState.IN_ROUND) {
            player.send("TIMER|" + timeLeft);
        }

        if (currentRoundState != null) {
            player.send("SPRITE_PLACEMENTS|" + buildSpritePlacementMessage());
        }
        sendScoreUpdate(player);
    }

    private String buildSpritePlacementMessage() {
        StringBuilder builder = new StringBuilder();

        if (currentRoundState == null) {
            return "";
        }

        for (ActiveSprite sprite : currentRoundState.getLeftSprites()) {
            appendSprite(builder, BackgroundSide.LEFT, sprite);
        }

        for (ActiveSprite sprite : currentRoundState.getRightSprites()) {
            appendSprite(builder, BackgroundSide.RIGHT, sprite);
        }

        return builder.toString();
    }

    private void appendSprite(StringBuilder builder, BackgroundSide side, ActiveSprite sprite) {
        builder.append(side).append(",");
        builder.append(sprite.getSprite().getID()).append(",");
        builder.append(sprite.getSprite().getImagePath()).append(",");
        builder.append(sprite.getSlotNumber()).append(",");
        builder.append(sprite.getX()).append(",");
        builder.append(sprite.getY()).append(",");
        builder.append(sprite.getSprite().getWidth()).append(",");
        builder.append(sprite.getSprite().getHeight()).append(";");
    }

    public void postLobbyUpdate() {
        postMessage("LOBBY_UPDATE|" + getLobbyMessage());
    }

    private String getLobbyMessage() {
        StringBuilder builder = new StringBuilder();

        builder.append(roomID).append("|");
        builder.append(theme).append("|");
        builder.append(roundCount).append("/3|");

        for (Player player : players) {
            builder.append(player.getName()).append(",");
        }

        return builder.toString();
    }

    private void postScoreUpdate() {
        postMessage("SCORE_UPDATE|" + getScoreMessage());
    }

    private void sendScoreUpdate(Player player) {
        player.send("SCORE_UPDATE|" + getScoreMessage());
    }

    private String getScoreMessage() {
        StringBuilder message = new StringBuilder();

        for (Player player : players) {
            message.append(player.getID()).append(",");
            message.append(player.getName()).append(",");
            message.append(player.getScore()).append(",");
            message.append(player.getColor()).append(";");
        }

        return message.toString();
    }

    private List<Player> getScoreSortedPlayers() {
        List<Player> sorted = new ArrayList<>(players);

        for (int i = 0; i < sorted.size(); i++) {
            int maxInd = i;

            for (int j = i + 1; j < sorted.size(); j++) {
                if (sorted.get(j).getScore() > sorted.get(maxInd).getScore()) {
                    maxInd = j;
                }
            }


            Player temp = sorted.get(i);
            sorted.set(i, sorted.get(maxInd));
            sorted.set(maxInd, temp);
        }
        return sorted;
    }

    private String buildLeaderboardMessage() {
        List<Player> sortedPlayers = getScoreSortedPlayers();

        StringBuilder leaderboardMessage = new StringBuilder();

        int place = 1;

        for (Player player : sortedPlayers) {
            if (place == 1) {
                leaderboardMessage.append(";;*** 1st Place *** ;;");
            } else if (place == 2) {
                leaderboardMessage.append(";;** 2nd Place ** ;");
            } else if (place == 3) {
                leaderboardMessage.append(";;* 3rd Place * ;");
            } else {
                leaderboardMessage.append(place).append("th Place ");
            }

            leaderboardMessage.append("Name: ").append(player.getName()).append(", Score: ").append(player.getScore())
                    .append(", Color: ").append(player.getColor()).append(";");

            place++;
        }

        return leaderboardMessage.toString();
    }

    public String getPlayersMessage() {
        StringBuilder builder = new StringBuilder();

        for (Player player : players) {
            builder.append("ID: ").append(player.getID()).append(", Name:");
            builder.append(player.getName()).append(", Score: ");
            builder.append(player.getScore()).append(" Color: ");
            builder.append(player.getColor()).append(";");
        }

        return builder.toString();
    }

    public void postChat(Player sender, String message) {
        postMessage("CHAT|" + sender.getName() + "|" + message);

        System.out.println("CHAT|" + sender.getName() + "|" + message);
    }

    public void postMessage(String message) {
        for (Player player : players) {
            player.send(message);
        }

        for (Player spectator : spectators) {
            spectator.send(message);
        }
    }

    public void removePlayer(Player player) {
        players.remove(player);
        spectators.remove(player);

        postLobbyUpdate();

        if (players.isEmpty()) {
            closeRoom();
        }
    }

    private void closeRoom() {
        state = GameState.OVER;

        lobbyManager.removeRoom(roomID);
    }

    public GameState getState() {
        return state;
    }

    // CHANGED
    public List<ActiveSprite> getActiveSprites(){
        List<ActiveSprite> allSprites = new ArrayList<>();
        if(currentRoundState != null)
        {
            allSprites.addAll(currentRoundState.getLeftSprites());
            allSprites.addAll(currentRoundState.getRightSprites());
        }
        return allSprites;
    }

    public String getRoomID() {
        return roomID;
    }
    private void setRoomID(String newID){
        this.roomID = newID;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme){
        this.theme = theme;
    }

    // CHANGED THIS TO PLAYERS.SIZE.
    public int getPlayerCount() {
        return players.size();
    }
    private void setPlayerCount(int count){
        this.playerCount = count;
    }

    // CHANGED SAME RULES AS GETPLAYERCOUNT.
    public int getSpectatorCount() {
        return spectators.size();
    }

    private void setSpectatorCount(int spectatorCount) {
        this.spectatorCount = spectatorCount;
    }

    public int getRoundCount() {
        return roundCount;
    }

    private void setRoundCount(int roundCount) {
        this.roundCount = roundCount;
    }

    public int getTimeLeft() {
        return timeLeft;
    }

    public int getTotalRounds() {
        return totalRounds;
    }

    public String getCurrentBackgroundPath(){return currentBackgroundPath;}

    public ArrayList<Player> getPlayers() {
        return new ArrayList<>(players);
    }
}
