package command;

import hero.Hero;


public class HealCommand implements BattleCommand {
    private Hero hero;
    private int healAmount;
    
    public HealCommand(Hero hero, int healAmount) {
        this.hero = hero;
        this.healAmount = healAmount;
    }
    
    @Override
    public void execute() {
        hero.heal(healAmount);
    }
    
    @Override
    public void undo() {
        System.out.println("Cannot undo healing");
    }
    
    @Override
    public String getDescription() {
        return hero.getName() + " heals for " + healAmount + " HP";
    }
}


