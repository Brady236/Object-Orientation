public class Main {
    public static void main(String[] args) {
        
        SoccerTeam varsityTeam = new SoccerTeam("Indiana Tech Warriors", "WHAC");

        
        SoccerPlayer p1 = new SoccerPlayer("Marcus Vance", 9, "Forward");
        SoccerPlayer p2 = new SoccerPlayer("Liam Carter", 8, "Midfielder");
        SoccerPlayer p3 = new SoccerPlayer("Noah Silva", 4, "Defender");

       
        p1.scoreGoal();
        p1.scoreGoal();
        p2.scoreGoal();
        p3.setPosition("Center Back");

        
        varsityTeam.addPlayer(p1);
        varsityTeam.addPlayer(p2);
        varsityTeam.addPlayer(p3);

        
        varsityTeam.displayRoster();
    }
}