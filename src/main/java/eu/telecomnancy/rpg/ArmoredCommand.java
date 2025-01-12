package eu.telecomnancy.rpg;

public class ArmoredCommand implements Command {
    private GameFacade gameFacade;
    private GameCharacter character;
    private int armor;

    public ArmoredCommand(GameFacade gameFacade, GameCharacter character, int armor) {
        this.gameFacade = gameFacade;
        this.character = character;
        this.armor = armor;
    }

    @Override
    public void execute() {
        gameFacade.armoredCharacter(character, armor);
    }

    @Override
    public void undo() {
        // gameFacade.removeTeam(character); // This line is not needed // This line is not needed
    }

    public int getArmor() {
        return armor ;
    }
    public void setArmor(int a) {
        this.armor = a;
    }

}