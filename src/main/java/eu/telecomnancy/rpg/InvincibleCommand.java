package eu.telecomnancy.rpg;

public class InvincibleCommand implements Command {
        private GameFacade gameFacade;
        private GameCharacter character;
    
        public InvincibleCommand(GameFacade gameFacade, GameCharacter character) {
            this.gameFacade = gameFacade;
            this.character = character;
    }

    @Override
    public void execute() {
        gameFacade.invincibleCharacter(character);
    }

    @Override
    public void undo() {
        InvincibleDecorator characterTemp = (InvincibleDecorator) this.character;
        String type = characterTemp.getType();
        int attribute = characterTemp.getAttribute();
        if (type.equals("Warrior")) {
            Warrior warrior = (Warrior) character;
            warrior.setStrength(attribute);
        } else if (type.equals("Wizard")) {
            Wizard wizard = (Wizard) character;
            wizard.setIntelligence(attribute);
        } else if (type.equals("Healer")) {
            Healer healer = (Healer) character;
            healer.setWisdom(attribute);
        }
        // gameFacade.removeTeam(character); // This line is not needed // This line is not needed
    }

}