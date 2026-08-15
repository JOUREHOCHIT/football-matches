
import java.util.ArrayList;

public class Team
{
    // goals for and against are set at zero and then can be increased by accessing a match involving the team
    private String teamName;
    private int totalGoalsFor;
    private int totalGoalsAgainst;
    private int totalPoints;
    private int [] stats;
    private ArrayList<FootMatch> results;

    //constructor function sets name of team
    public  Team(String tname)
    {
        try {
            teamName = tname;
            totalGoalsFor = 0;
            totalGoalsAgainst = 0;
            totalPoints = 0;
            results = new ArrayList<FootMatch>();
            stats = new int[3];
        }
        catch(Exception e) {
            System.out.println("Please enter a team name next time");
        }
    }
    /*
     * this method checks if the match involves this team
     * then gets the goals for and against this team
     * adding them to the cumulative record.
     */
    public String getMatchResult(FootMatch thisMatch) {
        // Get the home and away team names and goals
        String homeTeam = thisMatch.getHomeTeamName();
        String awayTeam = thisMatch.getAwayTeamName();
        int homeGoals = thisMatch.getHomeGoals();
        int awayGoals = thisMatch.getAwayGoals();
        if (homeTeam.equals(teamName)) {
            totalGoalsFor += homeGoals;
            totalGoalsAgainst += awayGoals;
            if (homeGoals > awayGoals) {
                totalPoints += 3;
                return "Win";
            } else if (homeGoals == awayGoals) {
                totalPoints += 1;
                return "Draw";
            } else {
                return "Loss";
            }
        } else if (awayTeam.equals(teamName)) {
            totalGoalsFor += awayGoals;
            totalGoalsAgainst += homeGoals;
            if (awayGoals > homeGoals) {
                totalPoints += 3;
                return "Win";
            } else if (homeGoals == awayGoals) {
                totalPoints += 1;
                return "Draw";
            } else {
                return "Loss";
            }
        } else {
            return null;
        }
    }

    private void updateStatistics() {
        stats[0] = totalGoalsFor;
        stats[1] = totalGoalsAgainst;
        stats[2] = totalPoints;
        for (FootMatch match : results) {
            String result = getMatchResult(match);
        }
    }

    public String getTeamName() {
        return teamName;
    }

    public int[] getStats() {
        return stats;
    }

    public void addMatchResult(FootMatch match) {
        results.add(match);
        String result = getMatchResult(match);
        updateStatistics();
    }

    public void listHomeMatches() {
        System.out.println("Hometeam is " + teamName + ":");
        for (FootMatch match : results) {
            if (match.getHomeTeamName().equals(teamName)) {
                System.out.println(match);
            }
        }
    }

    public void listAwayMatches() {
        System.out.println("Awayteam is " + teamName + ":");
        for (FootMatch match : results) {
            if (match.getAwayTeamName().equals(teamName)) {
                System.out.println(match);
            }
        }
    }

    public void listAllMatches() {
        System.out.println("All matchs are " + teamName + ":");
        for (FootMatch match : results) {
            System.out.println(match);
        }
    }

    public void listMatchesByOpponentsName(String aName) {
        System.out.println("Matches against " + aName + " for " + teamName + ":");
        for (FootMatch match : results) {
            String homeTeam = match.getHomeTeamName();
            String awayTeam = match.getAwayTeamName();
            if ((homeTeam.equals(teamName) && awayTeam.equals(aName)) || (homeTeam.equals(aName) && awayTeam.equals(teamName))) {
                System.out.println(match);
            }
        }
    }

    public void listMatchesWon() {
        System.out.println("Matches won by " + teamName + ":");
        for (FootMatch match : results) {
            String result = getMatchResult(match);
            if (result != null && result.equals("Win")) {
                System.out.println(match);
            }
        }
    }

    public void listMatchesLost() {
        System.out.println("Matches lost by " + teamName + ":");
        for (FootMatch match : results) {
            String result = getMatchResult(match);
            if (result != null && result.equals("Loss")) {
                System.out.println(match);
            }
        }
    }

    public String toString() {
        return "Total Goals For:" + totalGoalsFor + "\nTotal Goals Against:" + totalGoalsAgainst + "\nTotal Points:" + totalPoints;
    }
}