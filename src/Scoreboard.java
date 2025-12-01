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
        if (points == 0) active = !active;
        else
        {
            if (active) score[0] += points;
            else score[1] += points;
        }
    }
    public String getScore()
    {
        String message = String.valueOf(score[0]) + " - " + String.valueOf(score[1]);
        if (active) message += " - " + team1;
        else message += " - " + team2;
        return message;
    }
    public String winner()
    {
        if (score[0] > score[1]) return team1;
        else return team2;
    }
}
