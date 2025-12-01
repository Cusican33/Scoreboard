import java.io.FileNotFoundException;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main
{

    public static void main(String[] args) throws IOException
    {
        System.out.println(read());
    }
    public static String read() throws FileNotFoundException
    {
        int[] scores = new int[7];
        String[] names = {"Red", "Orange", "Yellow", "Green", "Blue", "Indigo", "Violet"};
        String team1;
        String team2;
        File f = new File("Scoreboard.txt");
        Scanner s = new Scanner(f);
        while (s.hasNext())
        {
            team1 = s.next();
            team2 = s.next();
            Scoreboard S = new Scoreboard(team1, team2);
            while(s.hasNextInt())
            {
                S.recordPlay(s.nextInt());
            }
            for (int i = 0; i < 7; i++)
            {
                if (S.winner().equals(names[i])) scores[i]++;
            }
        }
        return "Red: "    + scores[0] + " Orange: " + scores[1] + " Yellow: " + scores[2] + " Green: "  + scores[3] + " Blue: "   + scores[4] + " Indigo: " + scores[5] + " Violet: " + scores[6];
    }
}
