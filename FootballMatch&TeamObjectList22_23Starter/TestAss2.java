
public class TestAss2
{
    private Team team1;
    private Team team2;
    private Team team3;
    private Team team4;
    private FootMatch match12;
    private FootMatch match31;
    private FootMatch match23;
    private FootMatch match42;
    public TestAss2()
    {
        team1 = new Team("PSG");
        team2 = new Team("Tottenham Hotspur");
        team3 = new Team("AC Milan");
        team4 = new Team("Real Madrid");
        match12 = new FootMatch("PSG", "Tottenham Hotspur");
        match31 = new FootMatch("AC Milan", "PSG");
        match23 = new FootMatch("Tottenham Hotspur", "AC Milan");
        match42 = new FootMatch("Real Madrid", "PSG");

    }
    public void testTeam()
    {
        team1.addMatchResult(match12);
        team1.addMatchResult(match31);
        team2.addMatchResult(match12);
        team2.addMatchResult(match23);
        team3.addMatchResult(match31);
        team3.addMatchResult(match23);
        team4.addMatchResult(match42);
        System.out.println(team1); // Expected output: Total Goals For:2 Total Goals Against:1 Total Points:6
        System.out.println(team2); // Expected output: Total Goals For:2 Total Goals Against:1 Total Points:6
        System.out.println(team3); // Expected output: Total Goals For:2 Total Goals Against:2 Total Points:2
        System.out.println(team4); // Expected output: Total Goals For:0 Total Goals Against:1 Total Points:0

    }
    public void testMatches()
    {
        match12.setResult(3, 2);
        match31.setResult(0, 0);
        match23.setResult(1, 1);
        match42.setResult(1, 4);
        match12.printResult(); // Expected output: PSG win!
        match31.printResult(); // Expected output: It's a draw!
        match23.printResult(); // Expected output: It's a draw!
        match42.printResult(); // Expected output: PSG win!

    }
}
