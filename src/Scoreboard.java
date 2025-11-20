public class Scoreboard
{
    private String team1;
    private String team2;
    private int[] score = {0, 0};
    private boolean active = true;
    public Scoreboard(String name1, String name2)
    {
        team1 = name1;
        team2 = name2;
    }
    public void recordPlay(int points)
    {

    }
    public String getScore()
    {
        String message = String.valueOf(score[0]) + " - " + String.valueOf(score[1]);
    }
}
