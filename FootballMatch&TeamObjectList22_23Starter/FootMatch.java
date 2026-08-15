
public class FootMatch
{
    private String homeTeamName;
    private String awayTeamName;
    private int homeGoals;
    private int awayGoals;
    // private String result;

    /**
     *constructor (set up before match takes place
     */
    public FootMatch(String hteam, String ateam)
    {
         homeTeamName = hteam.toLowerCase();
         awayTeamName = ateam.toLowerCase();      
    }
    /**
     * After match is played set the result
     */
    public void setResult(int hgoals, int agoals)
    {      
        homeGoals = hgoals;
        awayGoals = agoals;        
    }
    /**
     * get methods for the team object to invoke
     */
    public String getHomeTeamName()
    {
        return homeTeamName;
    }
        
     public String getAwayTeamName()
    {
        return awayTeamName;
    }
         
    public int getHomeGoals()
    {
        return homeGoals;
    }
    
    public int getAwayGoals()
    {
        return awayGoals;
    }
      
      
    public void printResult()
    {
    if (homeGoals > awayGoals){
        System.out.println(homeTeamName + " win!");
    }
    else if (homeGoals < awayGoals)
    {
        System.out.println(awayTeamName + " win!");
    }
    else
    {
        System.out.println("draw!");
    }
    }
    
    
    public String toString()
    {
        return "Result: " + homeTeamName + " " + homeGoals + " : " + awayTeamName + " " + awayGoals;
    }
   
}
