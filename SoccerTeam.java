import java.util.ArrayList;

public class SoccerTeam {
    
    private String teamName;
    private String division;
    private ArrayList<SoccerPlayer> roster;

    // Constructor matching UML (+)
    public SoccerTeam(String teamName, String division) {
        this.teamName = teamName;
        this.division = division;
        this.roster = new ArrayList<>();
    }

    // Methods matching UML (+)
    public void addPlayer(SoccerPlayer player) {
        if (player != null) {
            roster.add(player);
        }
    }

    public double getTeamAverageGoals() {
        if (roster.isEmpty()) {
            return 0.0;
        }
        int totalGoals = 0;
        for (SoccerPlayer player : roster) {
            totalGoals += player.getGoalsScored();
        }
        return (double) totalGoals / roster.size();
    }

    public void displayRoster() {
        System.out.println("=== " + teamName + " (" + division + ") ===");
        for (SoccerPlayer player : roster) {
            System.out.println(player.toString());
        }
        System.out.printf("Average Goals per Player: %.2f%n", getTeamAverageGoals());
    }
}