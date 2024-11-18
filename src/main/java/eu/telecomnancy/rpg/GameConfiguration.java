package eu.telecomnancy.rpg;

public class GameConfiguration {

    static GameConfiguration instance ;
    private int difficulty = 0 ;
    private int maxTeam = 2 ;
    
    static public GameConfiguration getInstance() {
        if (instance == null) {
            instance = new GameConfiguration() ;
        }
    return instance ;
    }
    
    public int getDifficulty() {
        return difficulty;
    }

    public int getMaxTeam() {
        return maxTeam;
    }

}
