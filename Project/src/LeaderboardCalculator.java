import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Scanner;

//Leaderbooard calculator just contains the static methods to parse through records and then display the top 5
public abstract class LeaderboardCalculator {

    // Method for reading top scores
    public static ArrayList<String> readScores(){
        ArrayList<String> rawScores = new ArrayList<>();
        try {
            File file = new File("LocalLeaderboard.txt");
            System.out.println(file.getAbsolutePath());
            try{
            if (!file.exists()) {
                file.createNewFile();
            }}catch (IOException e){
                e.printStackTrace();
            }
            Scanner input = new Scanner(file);

            while (input.hasNext()) {
                rawScores.add(input.nextLine());
            }
            input.close();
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
        for(int i = 0; i < readScores.size(); i++){
            int maxIndex = i;
            for(int j = i+1; j < readScores.size(); j++){
                int scoreJ = Integer.parseInt(readScores.get(j).split(",")[1]);
                int scoreMax = Integer.parseInt(readScores.get(maxIndex).split(",")[1]);
                if (scoreJ > scoreMax){ maxIndex = j;}
            }
            String temporary = readScores.get(i);
            readScores.set(i, readScores.get(maxIndex));
            readScores.set(maxIndex, temporary);
        }

        return readScores;
    }

}
