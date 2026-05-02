import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Scanner;

//Leaderbooard calculator just contains the static methods to parse through records and then display the top 5
public abstract class LeaderboardCalculator {

    // Method for reading top scores
    public static ArrayList<String> readScores(){
        ArrayList<String> rawScores = new ArrayList<>();
        try {
            Scanner input = new Scanner(new File("LocalLeaderboard.txt"));

            while (input.hasNext()) {
                rawScores.add(input.nextLine());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return rawScores;
    }

    //Method for adding scores
    public static void newScore(String username, int score){
        try {
            Formatter formatter = new Formatter("LocalLeaderboard.txt");
            formatter.format(username + "," + score + "\n");
            formatter.flush();
            formatter.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> rankScores(ArrayList<String> readScores){
        ArrayList<String> rankedScores = new ArrayList();
        for(int i = 0; i < readScores.size(); i++){
            int maxIndex = i;

        }

        return rankedScores;
    }


}
