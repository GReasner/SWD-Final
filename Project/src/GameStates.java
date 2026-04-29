public enum GameStates {
    WAITING, //game is open but not yet started
    IN_ROUND, // round/timer running, players can click and check against server and receive response
    BETWEEN_ROUNDS, // round ended, show results and load next round, no interaction
    FINAL_LEADERBOARD, // game complete, show rankings, no interaction
    OVER; // game ended, room ended or reset, players and spectators sent to lobby

    public boolean isPlayable() {
        return this == IN_ROUND;
    }

    public boolean isNotPlayable() {
        return this != IN_ROUND;
    }

    public boolean isLobby() {
        return this == WAITING;
    }

    public boolean isFinished() {
        return this == FINAL_LEADERBOARD;
    }

    public boolean isClosed(){
        return this == OVER;
    }
}
