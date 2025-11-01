package command;

import hero.Hero;
import strategy.AttackStrategy;


public class ChangeStrategyCommand implements BattleCommand {
    private Hero hero;
    private AttackStrategy newStrategy;
    private AttackStrategy previousStrategy;
    
    public ChangeStrategyCommand(Hero hero, AttackStrategy newStrategy) {
        this.hero = hero;
        this.newStrategy = newStrategy;
        this.previousStrategy = hero.getAttackStrategy();
    }
    
    @Override
    public void execute() {
        hero.setAttackStrategy(newStrategy);
    }
    
    @Override
    public void undo() {
        hero.setAttackStrategy(previousStrategy);
        System.out.println("Undo: Restored previous strategy");
    }
    
    @Override
    public String getDescription() {
        return hero.getName() + " changes strategy to " + newStrategy.getStrategyName();
    }
}


