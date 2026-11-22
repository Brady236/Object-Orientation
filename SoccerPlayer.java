public class SoccerPlayer {
    
    private String name;
    private int jerseyNumber;
    private String position;
    private int goalsScored;

    // Constructor matching UML (+)
    public SoccerPlayer(String name, int jerseyNumber, String position) {
        this.name = name;
        this.jerseyNumber = jerseyNumber;
        this.position = position;
        this.goalsScored = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public String getPosition() {
        return position;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    // Setter
    public void setPosition(String position) {
        this.position = position;
    }

    // Behavior method
    public void scoreGoal() {
        this.goalsScored++;
    }

    @Override
    public String toString() {
        return "#" + jerseyNumber + " " + name + " (" + position + ") - Goals: " + goalsScored;
    }
}