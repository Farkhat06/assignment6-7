package command;

import hero.Hero;


public class SpecialAbilityCommand implements BattleCommand {
    private Hero user;
    private Hero target;
    
    public SpecialAbilityCommand(Hero user, Hero target) {
        this.user = user;
        this.target = target;
    }
    
    @Override
    public void execute() {
        user.useSpecialAbility(target);
    }
    
    @Override
    public void undo() {
        System.out.println("Cannot undo special ability");
    }
    
    @Override
    public String getDescription() {
        return user.getName() + " uses special ability on " + target.getName();
    }
}


