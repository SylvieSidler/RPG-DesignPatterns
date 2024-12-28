package eu.telecomnancy.rpg;

public class GameConfiguration {

    private static GameConfiguration instance ;
    private int difficulty = 0 ;
    private int maxTeam = 5 ;

    // Constructeur privé
    private GameConfiguration() {
        super() ;
    }
    
    // Méthode pour récupérer l'instance unique ou la créer si elle n'existe pas
    static final public GameConfiguration getInstance() {
        if (GameConfiguration.instance == null) {
            // synchronized : empêche toute instanciation multiple même par différents threads
            synchronized(GameConfiguration.class) {
              if (GameConfiguration.instance == null) {
                GameConfiguration.instance = new GameConfiguration();
              }
            }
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
